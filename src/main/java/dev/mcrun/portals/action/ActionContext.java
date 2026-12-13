package dev.mcrun.portals.action;

import dev.mcrun.portals.Portals;
import org.bukkit.entity.Player;

/**
 * Action 执行上下文。
 *
 * @author ameessiaha
 */
public final class ActionContext {

    private final Portals plugin;
    private final Player player;

    public ActionContext(Portals plugin, Player player) {
        this.plugin = plugin;
        this.player = player;
    }

    public Portals getPlugin() {
        return plugin;
    }

    public Player getPlayer() {
        return player;
    }
}