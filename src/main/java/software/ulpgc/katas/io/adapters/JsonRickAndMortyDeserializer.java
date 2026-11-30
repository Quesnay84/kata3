package software.ulpgc.katas.io.adapters;

import com.google.gson.*;
import software.ulpgc.katas.io.adapters.dtos.CharacterDTO;
import software.ulpgc.katas.io.ports.CastDeserializer;
import software.ulpgc.katas.model.CastMember;

import java.util.List;
import java.util.stream.StreamSupport;

public class JsonRickAndMortyDeserializer implements CastDeserializer {

    @Override
    public List<CastMember> deserialize(String json) {
        return deserialize(resultOf(new Gson().fromJson(json, JsonObject.class)));
    }

    private JsonArray resultOf(JsonObject jsonObject) {
        if (jsonObject == null || ! jsonObject.has("results")) throw new JsonParseException("No result");
        return jsonObject.getAsJsonArray("results");
    }

    private List<CastMember> deserialize(JsonArray array) {
        return StreamSupport.stream(array.spliterator(), false)
                .map(this::deserialize)
                .toList();
    }
    private CastMember deserialize(JsonElement jsonElement) {
        return deserialize(new Gson().fromJson(jsonElement, CharacterDTO.class));
    }
    private CastMember deserialize(CharacterDTO dto) {
        return new CastMember(dto.name(), dto.species());
    }
}
