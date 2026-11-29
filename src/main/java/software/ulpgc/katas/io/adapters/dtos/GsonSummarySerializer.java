package software.ulpgc.katas.io.adapters.dtos;

import com.google.gson.GsonBuilder;
import software.ulpgc.katas.io.ports.SummarySerializer;
import software.ulpgc.katas.model.CastSummary;

public class GsonSummarySerializer implements SummarySerializer {
    @Override
    public String serialize(CastSummary characters) {
        return new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create().toJson(characters);
    }
}
