package dev.mcrun.portals.action;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.action.impl.BungeeTeleportAction;
import dev.mcrun.portals.action.impl.MessageAction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/**
 * 根据 YAML 配置创建 Action 实例。
 *
 * @author ameessiaha
 */
public final class ActionFactory {

    private static final String KEY_TYPE = "type";
    private static final String KEY_SERVER = "server";
    private static final String KEY_MESSAGE = "message";
    private static final String KEY_TEXT = "text";

    private final Portals plugin;

    public ActionFactory(Portals plugin) {
        this.plugin = plugin;
    }

    /**
     * 批量创建 Action；单条配置错误只记录日志，不影响其他条目。
     */
    public List<Action> createAll(List<Map<?, ?>> rawActions) {
        List<Action> result = new ArrayList<>(rawActions.size());
        for (Map<?, ?> raw : rawActions) {
            try {
                result.add(create(raw));
            } catch (RuntimeException e) {
                plugin.getLogger().log(Level.WARNING, "创建 Action 失败: " + raw, e);
            }
        }
        return result;
    }

    private Action create(Map<?, ?> raw) {
        Object typeValue = raw.get(KEY_TYPE);
        if (typeValue == null) {
            throw new IllegalArgumentException("Action 缺少 " + KEY_TYPE + " 字段");
        }
        ActionType type = ActionType.fromKey(typeValue.toString());
        if (type == null) {
            throw new IllegalArgumentException("未知的 Action 类型: " + typeValue);
        }
        return switch (type) {
            case BUNGEE_TELEPORT -> new BungeeTeleportAction(
                    plugin,
                    asString(raw.get(KEY_SERVER), "lobby"),
                    asString(raw.get(KEY_MESSAGE), "")
            );
            case MESSAGE -> new MessageAction(asString(raw.get(KEY_TEXT), ""));
        };
    }

    private static String asString(Object value, String defaultValue) {
        return value == null ? defaultValue : value.toString();
    }
}