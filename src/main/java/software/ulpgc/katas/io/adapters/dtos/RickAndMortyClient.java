package software.ulpgc.katas.io.adapters.dtos;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class RickAndMortyClient {
    private final HttpClient httpClient;
    private final URI uri;
    private final Duration duration;

    public RickAndMortyClient(HttpClient httpClient, URI uri, Duration duration) {
        this.httpClient = httpClient;
        this.uri = uri;
        this.duration = duration;
    }
    public String fetchRickAndMorty() throws IOException, InterruptedException {
        return bodyOf(httpClient.send(request(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)));
    }

    private String bodyOf(HttpResponse<String> send) {
        if (send.statusCode() != 200) {
            throw new RuntimeException(send.statusCode() + " -> " + uri);
        }
        return send.body();
    }

    private HttpRequest request() {
        return HttpRequest.newBuilder().uri(uri).GET().timeout(duration).build();
    }
}
