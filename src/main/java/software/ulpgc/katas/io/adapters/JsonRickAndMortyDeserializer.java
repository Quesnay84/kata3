package software.ulpgc.katas.io.adapters;

import com.google.gson.*;
import software.ulpgc.katas.io.adapters.dtos.CharacterDto;
import software.ulpgc.katas.io.ports.CastDeserializer;
import software.ulpgc.katas.model.CastMember;
import software.ulpgc.katas.model.CastSummary;
import software.ulpgc.katas.model.Status;

import java.util.List;
import java.util.stream.StreamSupport;

public class JsonRickAndMortyDeserializer implements CastDeserializer {
    @Override
    public List<CastMember> deserialize(String s) {
        return deserialize(resultOf(new Gson().fromJson(s, JsonObject.class)));
    }

    private JsonArray resultOf(JsonObject page) {
        if (page == null || page.has("result")) throw new JsonParseException("Error parsing JSON result");
        return page.getAsJsonArray("results");


    }

    private List<CastMember> deserialize(JsonArray page) {
        return StreamSupport.stream(page.spliterator(), false)
                .map(this::deserialize).toList();
    }

    private CastMember deserialize(JsonElement page) {
        return deserialize(new Gson().fromJson(page, CharacterDto.class));
    }

    private CastMember deserialize(CharacterDto character) {
        return new CastMember(character.name, Status.valueOf(character.status), character.species);
    }
}
