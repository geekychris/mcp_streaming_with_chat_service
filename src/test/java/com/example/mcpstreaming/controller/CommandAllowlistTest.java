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

/** MCPSTREAM-1: with a token configured, the allowlist and working-directory confinement still apply. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
    "mcp.streaming.security.auth-token=secret",
    "mcp.streaming.security.allowed-commands=echo"
})
class CommandAllowlistTest {

    @Autowired
    private WebTestClient client;

    private WebTestClient.ResponseSpec call(String token, Map<String, Object> params) {
        WebTestClient.RequestBodySpec spec = client.post().uri("/api/mcp/request")
            .contentType(MediaType.APPLICATION_JSON);
        if (token != null) {
            spec.header("Authorization", "Bearer " + token);
        }
        return spec.bodyValue(new McpRequest("execute_command", params)).exchange();
    }

    @Test
    void wrongTokenIsRefused() {
        call("nope", Map.of("command", "echo hi")).expectStatus().isUnauthorized();
    }

    @Test
    void commandNotOnAllowlistIsRefused(@TempDir Path dir) {
        Path marker = dir.resolve("marker");
        call("secret", Map.of("command", "touch " + marker)).expectStatus().isForbidden();
        assertFalse(Files.exists(marker));
    }

    @Test
    void pathQualifiedExecutableIsRefused() {
        call("secret", Map.of("command", "/bin/echo hi")).expectStatus().isForbidden();
    }

    @Test
    void shellMetacharactersAreNotInterpreted(@TempDir Path dir) {
        Path marker = dir.resolve("marker");
        call("secret", Map.of("command", "echo hi; touch " + marker)).expectStatus().isOk();
        assertFalse(Files.exists(marker));
    }

    @Test
    void workingDirectoryOutsideRootIsRefused() {
        call("secret", Map.of("command", "echo hi", "working_directory", "/"))
            .expectStatus().isForbidden();
    }

    @Test
    void allowedCommandWithValidTokenRuns() {
        call("secret", Map.of("command", "echo hi")).expectStatus().isOk()
            .expectBody().jsonPath("$.type").isEqualTo("response");
    }
}
