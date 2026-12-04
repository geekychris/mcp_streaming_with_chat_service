package com.example.mcpstreaming.service;

import com.example.mcpstreaming.model.CommandResult.CommandExecution;
import com.example.mcpstreaming.config.CommandSecurityProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Service for executing system commands with reactive streaming support.
 * Provides both blocking and streaming command execution with security considerations.
 */
@Service
public class CommandExecutionService {
    
    private static final Logger logger = LoggerFactory.getLogger(CommandExecutionService.class);
    private static final Duration DEFAULT_TIMEOUT = Duration.ofMinutes(5);
    private final CommandSecurityProperties security;

    public CommandExecutionService(CommandSecurityProperties security) {
        this.security = security;
    }

    /**
     * Executes a command and returns the complete result.
     */
    public Mono<CommandExecution> executeCommand(String command, String workingDirectory, Duration timeout) {
        return Mono.fromCallable(() -> {
            long startTime = System.currentTimeMillis();
            
            ProcessBuilder processBuilder = createProcessBuilder(command, workingDirectory);
            
            try {
                Process process = processBuilder.start();
                
                // Read stdout and stderr
                StringBuilder stdout = new StringBuilder();
                StringBuilder stderr = new StringBuilder();
                
                // Read streams in parallel
                Thread stdoutReader = new Thread(() -> {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            stdout.append(line).append("\n");
                        }
                    } catch (IOException e) {
                        logger.warn("Error reading stdout: {}", e.getMessage());
                    }
                });
                
                Thread stderrReader = new Thread(() -> {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            stderr.append(line).append("\n");
                        }
                    } catch (IOException e) {
                        logger.warn("Error reading stderr: {}", e.getMessage());
                    }
                });
                
                stdoutReader.start();
                stderrReader.start();
                
                // Wait for process completion with timeout
                boolean finished = process.waitFor(timeout.toMillis(), TimeUnit.MILLISECONDS);
                
                if (!finished) {
                    process.destroyForcibly();
                    throw new RuntimeException("Command timed out after " + timeout.toMillis() + "ms");
                }
                
                // Wait for stream readers to complete
                stdoutReader.join(1000);
                stderrReader.join(1000);
                
                long executionTime = System.currentTimeMillis() - startTime;
                int exitCode = process.exitValue();
                
                return new CommandExecution(
                    command,
                    exitCode,
                    stdout.toString().trim(),
                    stderr.toString().trim(),
                    executionTime
                );
                
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException("Error executing command: " + e.getMessage(), e);
            }
        });
    }
    
    /**
     * Executes a command with default timeout.
     */
    public Mono<CommandExecution> executeCommand(String command, String workingDirectory) {
        return executeCommand(command, workingDirectory, DEFAULT_TIMEOUT);
    }
    
    /**
     * Executes a command and streams the output in real-time.
     */
    public Flux<String> executeCommandStream(String command, String workingDirectory, boolean includeStderr) {
        return Flux.create(sink -> {
            try {
                ProcessBuilder processBuilder = createProcessBuilder(command, workingDirectory);
                Process process = processBuilder.start();
                
                // Stream stdout
                Thread stdoutReader = new Thread(() -> {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            sink.next("STDOUT: " + line);
                        }
                    } catch (IOException e) {
                        sink.error(new RuntimeException("Error reading stdout: " + e.getMessage(), e));
                    }
                });
                
                final Thread stderrReaderRef;
                if (includeStderr) {
                    stderrReaderRef = new Thread(() -> {
                        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {
                            String line;
                            while ((line = reader.readLine()) != null) {
                                sink.next("STDERR: " + line);
                            }
                        } catch (IOException e) {
                            sink.error(new RuntimeException("Error reading stderr: " + e.getMessage(), e));
                        }
                    });
                } else {
                    stderrReaderRef = null;
                }
                
                stdoutReader.start();
                if (stderrReaderRef != null) {
                    stderrReaderRef.start();
                }
                
                // Wait for process completion
                new Thread(() -> {
                    try {
                        int exitCode = process.waitFor();
                        stdoutReader.join();
                        if (stderrReaderRef != null) {
                            stderrReaderRef.join();
                        }
                        sink.next("EXIT_CODE: " + exitCode);
                        sink.complete();
                    } catch (InterruptedException e) {
                        process.destroyForcibly();
                        sink.error(new RuntimeException("Command execution interrupted", e));
                    }
                }).start();
                
            } catch (Exception e) {
                sink.error(e);
            }
        });
    }
    
    /**
     * Collects basic system info using allowlisted commands only (each exec'd directly, no shell).
     * Commands that are not on the allowlist are refused like any other.
     */
    public Mono<CommandExecution> getSystemInfo() {
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            return executeCommand("systeminfo", null);
        }
        return executeCommand("uname -a", null)
            .flatMap(u -> executeCommand("uptime", null).map(t -> combine("uname -a; uptime", u, t)));
    }

    /**
     * Lists running processes. Requires {@code ps} (or {@code tasklist} on Windows) to be allowlisted.
     */
    public Mono<CommandExecution> listProcesses() {
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            return executeCommand("tasklist", null);
        }
        return executeCommand("ps aux", null);
    }

    private static CommandExecution combine(String label, CommandExecution a, CommandExecution b) {
        return new CommandExecution(label, b.getExitCode() != 0 ? b.getExitCode() : a.getExitCode(),
            a.getStdout() + "\n" + b.getStdout(), (a.getStderr() + "\n" + b.getStderr()).trim(),
            a.getExecutionTimeMs() + b.getExecutionTimeMs());
    }

    /**
     * Builds a ProcessBuilder that execs the allowlisted executable directly with its arguments
     * (no shell is ever involved) inside a confined working directory.
     */
    private ProcessBuilder createProcessBuilder(String command, String workingDirectory) {
        List<String> argv = parseAndValidate(command);
        ProcessBuilder processBuilder = new ProcessBuilder(argv);
        processBuilder.directory(resolveWorkingDirectory(workingDirectory).toFile());
        return processBuilder;
    }

    /**
     * Splits the command on whitespace and checks the executable against the allowlist.
     * Allowlist entries must be plain, non-exec-capable tools (never interpreters or tools such as
     * env, find, awk, git, python, sh, xargs, which can run arbitrary programs).
     * Shell metacharacters have no special meaning: they are passed as plain arguments.
     */
    private List<String> parseAndValidate(String command) {
        if (command == null || command.trim().isEmpty()) {
            throw new CommandNotAllowedException("Command cannot be null or empty");
        }
        List<String> argv = new ArrayList<>(List.of(command.trim().split("\\s+")));
        String executable = argv.get(0);
        if (executable.contains("/") || executable.contains("\\")
                || !security.getAllowedCommands().contains(executable)) {
            throw new CommandNotAllowedException("Command not allowed: " + executable);
        }
        Path root = commandRoot();
        for (String arg : argv.subList(1, argv.size())) {
            checkArgumentConfined(arg, root);
        }
        logger.info("Executing allowlisted command: {}", executable);
        return argv;
    }

    /**
     * Refuses arguments that could point outside the confined root: absolute or home-relative paths,
     * parent-directory segments (also inside {@code --opt=value}), and symlinks resolving outside the root.
     */
    private void checkArgumentConfined(String arg, Path root) {
        String value = arg.contains("=") ? arg.substring(arg.indexOf('=') + 1) : arg;
        for (String candidate : new String[] {arg, value}) {
            if (candidate.startsWith("/") || candidate.startsWith("\\") || candidate.startsWith("~")
                    || candidate.matches("^[A-Za-z]:.*")
                    || List.of(candidate.split("[/\\\\]")).contains("..")) {
                throw new CommandNotAllowedException("Argument refers to a path outside the allowed root: " + arg);
            }
        }
        if (!arg.startsWith("-")) {
            try {
                Path resolved = root.resolve(arg);
                if (Files.exists(resolved) && !resolved.toRealPath().startsWith(root)) {
                    throw new CommandNotAllowedException("Argument resolves outside the allowed root: " + arg);
                }
            } catch (IOException | java.nio.file.InvalidPathException e) {
                throw new CommandNotAllowedException("Invalid path argument: " + arg);
            }
        }
    }

    private Path commandRoot() {
        try {
            String rootSetting = security.getWorkingDirectoryRoot();
            return Paths.get(rootSetting.isEmpty() ? System.getProperty("user.dir") : rootSetting).toRealPath();
        } catch (IOException e) {
            throw new CommandNotAllowedException("Working directory not available");
        }
    }

    private Path resolveWorkingDirectory(String workingDirectory) {
        try {
            Path root = commandRoot();
            if (workingDirectory == null || workingDirectory.trim().isEmpty()) {
                return root;
            }
            Path requested = root.resolve(workingDirectory.trim()).toRealPath();
            if (!requested.startsWith(root) || !Files.isDirectory(requested)) {
                throw new CommandNotAllowedException("Working directory outside allowed root");
            }
            return requested;
        } catch (IOException e) {
            throw new CommandNotAllowedException("Working directory not available");
        }
    }

    /** Thrown when a command or working directory is refused by policy. */
    public static class CommandNotAllowedException extends org.springframework.web.server.ResponseStatusException {
        public CommandNotAllowedException(String message) {
            super(org.springframework.http.HttpStatus.FORBIDDEN, message);
        }
    }
}
