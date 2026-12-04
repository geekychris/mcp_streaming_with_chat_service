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
    "mcp.streaming.security.allowed-commands=echo,ls"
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
    void shellMetacharactersAreNotInterpreted() {
        String name = "mcpstream1-marker-" + java.util.UUID.randomUUID();
        Path marker = Path.of(System.getProperty("user.dir")).resolve(name);
        call("secret", Map.of("command", "echo hi; touch " + name)).expectStatus().isOk();
        assertFalse(Files.exists(marker));
    }

    @Test
    void absolutePathInjectionIsRefused(@TempDir Path dir) {
        Path marker = dir.resolve("marker");
        call("secret", Map.of("command", "echo hi; touch " + marker)).expectStatus().isForbidden();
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

    @Test
    void argumentsPointingOutsideRootAreRefused() {
        for (String cmd : new String[] {"ls /etc", "ls -R /", "ls ../..", "ls --file=/etc", "ls ~", "ls a/../../b"}) {
            call("secret", Map.of("command", cmd)).expectStatus().isForbidden();
        }
    }

    @Test
    void relativeArgumentInsideRootIsAllowed() {
        call("secret", Map.of("command", "ls src")).expectStatus().isOk();
    }

    @Test
    void streamEndpointsRefuseMissingAndWrongToken() {
        for (String uri : new String[] {"/api/mcp/sse-stream", "/api/mcp/stream"}) {
            for (String token : new String[] {null, "nope"}) {
                WebTestClient.RequestBodySpec spec = client.post().uri(uri).contentType(MediaType.APPLICATION_JSON);
                if (token != null) {
                    spec.header("Authorization", "Bearer " + token);
                }
                spec.bodyValue(new McpRequest("execute_command", Map.of("command", "echo hi"), true))
                    .exchange().expectStatus().value(code ->
                        org.junit.jupiter.api.Assertions.assertTrue(code == 401 || code == 403, uri + " -> " + code));
            }
        }
    }

    @Test
    void streamEndpointWithCorrectTokenRuns() {
        client.post().uri("/api/mcp/sse-stream").contentType(MediaType.APPLICATION_JSON)
            .header("Authorization", "Bearer secret")
            .bodyValue(new McpRequest("execute_command", Map.of("command", "echo hi"), true))
            .exchange().expectStatus().isOk();
    }
}
