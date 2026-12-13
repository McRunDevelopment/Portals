package dev.mcrun.portals.portal;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.action.Action;
import dev.mcrun.portals.action.ActionContext;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/**
 * 一个已注册的传送门区域，包含方块范围与触发时执行的 Action 列表。
 *
 * @author ameessiaha
 */
public final class PortalRegion {

    public static final String KEY_WORLD = "world";
    public static final String KEY_MIN_X = "min.x";
    public static final String KEY_MIN_Y = "min.y";
    public static final String KEY_MIN_Z = "min.z";
    public static final String KEY_MAX_X = "max.x";
    public static final String KEY_MAX_Y = "max.y";
    public static final String KEY_MAX_Z = "max.z";
    public static final String KEY_ACTIONS = "actions";

    private final String name;
    private final BlockBox box;
    private final List<Action> actions;
    private final List<Map<?, ?>> rawActions;

    public PortalRegion(String name, BlockBox box, List<Action> actions, List<Map<?, ?>> rawActions) {
        this.name = name;
        this.box = box;
        this.actions = Collections.unmodifiableList(actions);
        this.rawActions = Collections.unmodifiableList(rawActions);
    }

    public boolean contains(Location location) {
        return box.contains(location);
    }

    /**
     * 触发该传送门的全部 Action，单个 Action 失败不会中断后续执行。
     */
    public void trigger(Portals plugin, Player player) {
        ActionContext context = new ActionContext(plugin, player);
        for (Action action : actions) {
            try {
                action.execute(context);
            } catch (RuntimeException e) {
                plugin.getLogger().log(Level.SEVERE,
                        "执行 Action 失败: type=" + action.getType() + ", portal=" + name, e);
            }
        }
    }

    /**
     * 序列化到配置节。
     */
    public void writeTo(ConfigurationSection section) {
        section.set(KEY_WORLD, box.getWorldName());
        section.set(KEY_MIN_X, box.getMinX());
        section.set(KEY_MIN_Y, box.getMinY());
        section.set(KEY_MIN_Z, box.getMinZ());
        section.set(KEY_MAX_X, box.getMaxX());
        section.set(KEY_MAX_Y, box.getMaxY());
        section.set(KEY_MAX_Z, box.getMaxZ());
        section.set(KEY_ACTIONS, rawActions);
    }

    public String getName() {
        return name;
    }

    public BlockBox getBox() {
        return box;
    }

    public List<Action> getActions() {
        return actions;
    }
}