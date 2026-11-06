package software.ulpgc.katas.io.ports;

import software.ulpgc.katas.model.ParseResult;

public interface CastDeserializer {
    ParseResult deserialize(String text);
}
