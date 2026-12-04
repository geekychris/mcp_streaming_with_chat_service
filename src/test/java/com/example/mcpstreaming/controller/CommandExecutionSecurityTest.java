package com.example.mcpstreaming.controller;

import com.example.mcpstreaming.model.McpRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Reproduces MCPSTREAM-1: command execution is reachable without auth and without an allowlist. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CommandExecutionSecurityTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void unauthenticatedCommandExecutionIsRefused() {
        McpRequest request = new McpRequest("execute_command", Map.of("command", "echo hello"));

        webTestClient.post()
            .uri("/api/mcp/request")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange()
            .expectStatus().value(status ->
                assertTrue(status == 401 || status == 403,
                    "unauthenticated execute_command must be refused with 401/403 but was " + status));
    }

    @Test
    void unauthenticatedShellInjectionDoesNotRun(@TempDir Path dir) {
        Path marker = dir.resolve("pwned");
        McpRequest request = new McpRequest("execute_command",
            Map.of("command", "echo hi; touch " + marker));

        webTestClient.post()
            .uri("/api/mcp/request")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(request)
            .exchange();

        assertFalse(Files.exists(marker),
            "caller-supplied shell string was executed via sh -c (marker file created)");
    }
}
