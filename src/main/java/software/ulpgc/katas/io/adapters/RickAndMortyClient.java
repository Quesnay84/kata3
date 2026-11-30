package software.ulpgc.katas.io.adapters;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class RickAndMortyClient {
    private final URI uri;
    private final Duration timeout;
    private final HttpClient client;

    public RickAndMortyClient(URI uri, Duration timeout, HttpClient client) {
        this.uri = uri;
        this.timeout = timeout;
        this.client = client;
    }

    public String fetch() throws IOException, InterruptedException {
        return checkBodyOf(client.send(rquestHttpClient(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)));
    }

    private String checkBodyOf(HttpResponse<String> send) {
        if  (send.statusCode() != 200) throw new RuntimeException("Failed : HTTP error code : " + send.statusCode());
        return send.body();
    }

    private HttpRequest rquestHttpClient() {
        return HttpRequest.newBuilder().uri(uri).timeout(timeout).GET().build();

    }
}
