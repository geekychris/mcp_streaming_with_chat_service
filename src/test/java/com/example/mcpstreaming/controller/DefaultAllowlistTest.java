package com.example.mcpstreaming.controller;

import com.example.mcpstreaming.model.McpRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.Map;

/** MCPSTREAM-1: the default allowlist contains only read-only tools (no state-mutating `date -s`). */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
    "mcp.streaming.security.auth-token=secret"
})
class DefaultAllowlistTest {

    @Autowired
    private WebTestClient client;

    @Test
    void dateIsNotInDefaultAllowlist() {
        client.post().uri("/api/mcp/request").contentType(MediaType.APPLICATION_JSON)
            .header("Authorization", "Bearer secret")
            .bodyValue(new McpRequest("execute_command", Map.of("command", "date -s 2000-01-01")))
            .exchange().expectStatus().isForbidden();
    }
}
