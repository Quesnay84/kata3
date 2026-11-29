package software.ulpgc.katas.io.adapters;

import com.google.gson.*;
import software.ulpgc.katas.io.adapters.dtos.CharacterDto;
import software.ulpgc.katas.io.ports.CastDeserializer;
import software.ulpgc.katas.model.CastMember;
import software.ulpgc.katas.model.Status;

import java.util.List;
import java.util.stream.StreamSupport;

public class JsonRickAndMortyDeserializer implements CastDeserializer {
    @Override
    public List<CastMember> deserialize(String json) {
        return deserialize(resultOf(new Gson().fromJson(json, JsonObject.class)));
    }

    private JsonArray resultOf(JsonObject page) {
        if(page == null || !page.has("results")) throw new JsonParseException("page is null");
        return page.getAsJsonArray("results");
    }
    private List<CastMember> deserialize(JsonArray results) {
        return StreamSupport.stream(results.spliterator(), false)
                .map(this::deserialize)
                .toList();
    }

    private CastMember deserialize(JsonElement element) {
        return deserialize(new Gson().fromJson(element, CharacterDto.class));
    }

    private CastMember deserialize(CharacterDto character) {
        return new CastMember(character.name, Status.valueOf(character.status), character.species);
    }
}
