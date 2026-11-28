package software.ulpgc.katas.io.adapters;

import com.google.gson.GsonBuilder;
import software.ulpgc.katas.io.ports.SummarySerializer;
import software.ulpgc.katas.model.CastSummary;

public class GsonSummarySerializer implements SummarySerializer {
    @Override
    public String serialize(CastSummary list) {
        return new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(list);
    }


}