package software.ulpgc.katas.io.adapters;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RickAndMortyClientTest {
    private HttpServer server;
    private HttpClient client;

    @BeforeEach
    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        server.createContext("/ok", exchange -> reply(exchange, 200, "{\"results\": []}"));
        server.createContext("/missing", exchange -> reply(exchange, 404, "{}"));
        server.createContext("/slow", exchange -> replyLate(exchange));
        server.start();
        client = HttpClient.newHttpClient();
    }

    @AfterEach
    public void stopServer() {
        client.close();
        server.stop(0);
    }

    @Test
    public void returns_body_when_status_is_200() throws Exception {
        assertEquals("{\"results\": []}", clientFor("/ok").fetch());
    }

    @Test
    public void http_error_status_is_reported() {
        assertThrows(RuntimeException.class, () -> clientFor("/missing").fetch());
    }

    @Test
    public void slow_server_causes_timeout() {
        assertThrows(HttpTimeoutException.class, () -> clientFor("/slow").fetch());
    }

    @Test
    public void stopped_server_causes_connection_failure() {
        RickAndMortyClient stopped = clientFor("/ok");
        server.stop(0);
        assertThrows(ConnectException.class, stopped::fetch);
    }

    private RickAndMortyClient clientFor(String path) {
        return new RickAndMortyClient(URI.create("http://localhost:" + server.getAddress().getPort() + path), Duration.ofMillis(300), client);
    }

    private void reply(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private void replyLate(HttpExchange exchange) throws IOException {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        reply(exchange, 200, "{\"results\": []}");
    }
}
