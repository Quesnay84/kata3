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
    public List<CastSummary> deserialize(String s) {
        return deserialize(resultOf(new Gson().fromJson(s, JsonObject.class)));
    }

    private String resultOf(JsonObject page) {
        if (page == null || page.has("result")) throw new JsonParseException("Error parsing JSON result");
        return page.get("result").getAsString();


    }

    private List<CastSummary> deserialize(JsonArray page) {
        return StreamSupport.stream(page.spliterator(), false)
                .map(this::deserialize).toList();
    }

    private CastSummary deserialize(JsonElement page) {
        return deserialize(new Gson().fromJson(page, JsonObject.class));
    }

    private CastMember deserialize(CharacterDto character ) {
        return new CastMember(character.name, Status.valueOf(character.status), character.species);
    }
}
