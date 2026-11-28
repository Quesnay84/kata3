package software.ulpgc.katas.io.ports;

import software.ulpgc.katas.model.CastMember;
import software.ulpgc.katas.model.CastSummary;

import javax.swing.event.ListDataEvent;
import java.util.List;

public interface CastDeserializer {
    List<CastMember> deserialize(String s);
}
