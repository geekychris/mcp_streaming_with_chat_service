package com.example.mcpstreaming.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Security settings for the execute_command operation (prefix {@code mcp.streaming.security}).
 *
 * <p>Safe by default: with no {@code authToken} configured command execution is disabled, and only
 * executables named in {@code allowedCommands} can ever be started (never through a shell).
 */
@Component
@ConfigurationProperties(prefix = "mcp.streaming.security")
public class CommandSecurityProperties {

    /** Bearer token required for execute_command. Blank means command execution is disabled. */
    private String authToken = "";

    /** Bare executable names that may be run. Anything else is refused. */
    private List<String> allowedCommands = new ArrayList<>();

    /** Directory commands are confined to. Blank means the process working directory. */
    private String workingDirectoryRoot = "";

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken == null ? "" : authToken.trim();
    }

    public List<String> getAllowedCommands() {
        return allowedCommands;
    }

    public void setAllowedCommands(List<String> allowedCommands) {
        this.allowedCommands = allowedCommands == null ? new ArrayList<>() : allowedCommands;
    }

    public String getWorkingDirectoryRoot() {
        return workingDirectoryRoot;
    }

    public void setWorkingDirectoryRoot(String workingDirectoryRoot) {
        this.workingDirectoryRoot = workingDirectoryRoot == null ? "" : workingDirectoryRoot.trim();
    }

    public boolean isCommandExecutionEnabled() {
        return !authToken.isEmpty();
    }
}
