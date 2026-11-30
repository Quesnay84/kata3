package software.ulpgc.katas.model;

import java.util.List;

public record CastSummary(List<String> names, int total) {
    public static CastSummary speciesOf(List<CastMember> members) {
        return of(members.stream()
                .filter(m -> m.species().equals("Human"))
                .map(CastMember::name)
                .toList()
        );
    }

    private static CastSummary of(List<String> names) {
        return new CastSummary(names, names.size());
    }
}
