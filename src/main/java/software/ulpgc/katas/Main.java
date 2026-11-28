package software.ulpgc.katas;

import com.google.gson.JsonParseException;
import software.ulpgc.katas.io.adapters.GsonSummarySerializer;
import software.ulpgc.katas.io.adapters.HttpStatusException;
import software.ulpgc.katas.io.adapters.JsonRickAndMortyDeserializer;
import software.ulpgc.katas.io.adapters.RickAndMortyClient;
import software.ulpgc.katas.model.CastMember;
import software.ulpgc.katas.model.CastSummary;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build()) {
            String json = new RickAndMortyClient(client, URI.create(urlFrom(args)), Duration.ofSeconds(10)).fetch();
            List<CastMember> members = new JsonRickAndMortyDeserializer().deserialize(json);
            CastSummary summary = CastSummary.aliveOf(members);
            Files.writeString(Path.of("alive.json"), new GsonSummarySerializer().serialize(summary), StandardCharsets.UTF_8);
        } catch (HttpStatusException e) {
            System.err.println("HTTP error: " + e.getMessage());
        } catch (HttpTimeoutException e) {
            System.err.println("Timeout: " + e.getMessage());
        } catch (IOException | InterruptedException e) {
            System.err.println("Connection failed: " + e);
        } catch (JsonParseException e) {
            System.err.println("Invalid JSON response: " + e.getMessage());
        }
    }

    private static String urlFrom(String[] args) {
        return args.length > 0 ? args[0] : "https://rickandmortyapi.com/api/character";
    }
}