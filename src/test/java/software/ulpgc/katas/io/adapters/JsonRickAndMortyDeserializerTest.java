package software.ulpgc.katas.io.adapters;

import com.google.gson.JsonParseException;
import org.junit.jupiter.api.Test;
import software.ulpgc.katas.model.CastMember;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class JsonRickAndMortyDeserializerTest {
    private final JsonRickAndMortyDeserializer deserializer = new JsonRickAndMortyDeserializer();

    @Test
    public void reads_characters_from_results() {
        String json = "{\"results\": [{\"id\": 1, \"name\": \"Rick Sanchez\", \"status\": \"Alive\", \"species\": \"Human\"}]}";
        assertEquals(List.of(new CastMember("Rick Sanchez", "Human")), deserializer.deserialize(json));
    }

    @Test
    public void broken_json_is_rejected() {
        assertThrows(JsonParseException.class, () -> deserializer.deserialize("{\"results\": [ {\"name\": "));
    }

    @Test
    public void json_without_results_is_rejected() {
        assertThrows(JsonParseException.class, () -> deserializer.deserialize("{\"error\": \"x\"}"));
    }
}
