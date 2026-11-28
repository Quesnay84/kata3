package software.ulpgc.katas.model;

import java.util.List;

public record CastSummary(List<String> names, int total) {
    public static CastSummary aliveOf(List<CastMember> members) {
        return of(members.stream().filter(m -> m.status() == Status.Alive)
                .map(CastMember::name)
                .toList());
    }

    private static CastSummary of(List<String> list) {
        return new CastSummary(list, list.size());
    }
}
