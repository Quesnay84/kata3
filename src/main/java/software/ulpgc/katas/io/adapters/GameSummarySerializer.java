package software.ulpgc.katas.io.adapters;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonSerializer;
import software.ulpgc.katas.io.ports.SummarySerializer;
import software.ulpgc.katas.model.CastSummary;

public class GameSummarySerializer implements SummarySerializer {
    @Override
    public String Serialize(CastSummary list) {
        return new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(list);
    }
}
