package dev.mcrun.portals.selection;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 管理玩家选区的生命周期。
 *
 * @author ameessiaha
 */
public final class SelectionManager {

    private final Map<UUID, Selection> selections = new ConcurrentHashMap<>();

    public Selection getOrCreate(UUID playerId) {
        return selections.computeIfAbsent(playerId, key -> new Selection());
    }

    public Optional<Selection> find(UUID playerId) {
        return Optional.ofNullable(selections.get(playerId));
    }

    public void clear(UUID playerId) {
        selections.remove(playerId);
    }
}