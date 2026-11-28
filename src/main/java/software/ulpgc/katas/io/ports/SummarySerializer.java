package software.ulpgc.katas.io.ports;

import software.ulpgc.katas.model.CastSummary;

public interface SummarySerializer {
    String Serialize(CastSummary list);
}
