package software.ulpgc.katas.model;

import java.util.List;

public record CastSummary(List<String> name, int total) {
    public static CastSummary deadOf(List<CastMember> characters) {
        return of(characters.stream()
                .filter(m -> m.status() == Status.Dead)
                .map(CastMember::name)
                .toList()
        );
    }
    private static CastSummary of(List<String> names){
        return new CastSummary(names, names.size());
    }
}
