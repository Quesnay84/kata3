package software.ulpgc.katas.io.adapters;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import software.ulpgc.katas.model.CastSummary;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GsonSummarySerializerTest {
    @Test
    public void generated_json_can_be_parsed_back() {
        CastSummary summary = new CastSummary(List.of("Rick Sanchez", "Morty Smith"), 2);
        String json = new GsonSummarySerializer().serialize(summary);
        assertEquals(summary, new Gson().fromJson(json, CastSummary.class));
    }
}
