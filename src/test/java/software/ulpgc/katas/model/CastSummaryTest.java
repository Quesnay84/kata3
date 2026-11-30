package software.ulpgc.katas.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CastSummaryTest {
    @Test
    public void keeps_only_human_names() {
        List<CastMember> members = List.of(
                new CastMember("Rick Sanchez", "Human"),
                new CastMember("Birdperson", "Alien"),
                new CastMember("Morty Smith", "Human"));
        assertEquals(new CastSummary(List.of("Rick Sanchez", "Morty Smith"), 2), CastSummary.speciesOf(members));
    }

    @Test
    public void empty_list_gives_empty_summary() {
        assertEquals(new CastSummary(List.of(), 0), CastSummary.speciesOf(List.of()));
    }
}
