package software.ulpgc.katas;

import com.google.gson.JsonParseException;
import software.ulpgc.katas.io.adapters.GsonSummarySerializer;
import software.ulpgc.katas.io.adapters.JsonRickAndMortyDeserializer;
import software.ulpgc.katas.io.adapters.RickAndMortyClient;
import software.ulpgc.katas.model.CastMember;
import software.ulpgc.katas.model.CastSummary;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build()) {
            String json = new RickAndMortyClient(URI.create(urlFrom(args)), Duration.ofSeconds(10), client).fetch();
            List<CastMember> members = new JsonRickAndMortyDeserializer().deserialize(json);
            CastSummary summary = CastSummary.speciesOf(members);
            Files.writeString(Path.of("humans.json"), new GsonSummarySerializer().serialize(summary), StandardCharsets.UTF_8);
        } catch (RuntimeException e) {
            System.err.println("HTTP error: " + e.getMessage());
        } catch (IOException | InterruptedException e) {
            System.err.println("Connection failed: " + e);
        }
    }

    private static String urlFrom(String[] args) {
        return args.length > 0 ? args[0] : "https://rickandmortyapi.com/api/character";
    }
}