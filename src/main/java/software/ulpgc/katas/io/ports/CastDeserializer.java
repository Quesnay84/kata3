package software.ulpgc.katas.io.ports;

import software.ulpgc.katas.model.CastMember;

import java.util.List;

public interface CastDeserializer {
    List<CastMember> deserialize(String json);
}
