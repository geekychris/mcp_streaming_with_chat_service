package com.example.chatservice.service;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/** MCPSTREAM-1: the MCP service now requires a bearer token for execute_command. */
class McpClientServiceAuthTest {

    private HttpServer server;
    private final AtomicReference<String> seenAuth = new AtomicReference<>();

    @BeforeEach
    void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/api/mcp/operations", exchange -> {
            seenAuth.set(exchange.getRequestHeaders().getFirst("Authorization"));
            byte[] body = "{}".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    private McpClientService service(String token) {
        return new McpClientService("http://127.0.0.1:" + server.getAddress().getPort(), 5, 0, 1, token,
            Mockito.mock(HomeDirectoryService.class), Mockito.mock(MarkdownFormatterService.class));
    }

    @Test
    void sendsBearerTokenWhenConfigured() {
        service("secret").getAvailableOperations().block();
        assertEquals("Bearer secret", seenAuth.get());
    }

    @Test
    void sendsNoAuthorizationHeaderWhenTokenBlank() {
        service("").getAvailableOperations().block();
        assertNull(seenAuth.get());
    }
}
