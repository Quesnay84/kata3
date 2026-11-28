package software.ulpgc.katas.io.adapters;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class RickAndMortyClient {
   private final HttpClient client;
    private final URI uri;
    private final Duration timeout;

    public RickAndMortyClient(HttpClient client, URI uri, Duration timeout) {
        this.client = client;
        this.uri = uri;
        this.timeout = timeout;
    }

    public String fetch() throws IOException, InterruptedException {
        return bodyof(client.send(request(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)));
    }

    private String bodyof(HttpResponse<String> response) {
        if (response.statusCode() != 200) throw new HttpStatusException(response.statusCode(), uri);
        return response.body();
    }

    private HttpRequest request() {
        return HttpRequest.newBuilder().uri(uri).timeout(timeout).GET().build();
    }


}
