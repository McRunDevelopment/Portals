package dev.mcrun.portals.action;

/**
 * 内置 Action 类型枚举。
 *
 * @author ameessiaha
 */
public enum ActionType {

    /** 跨服传送（BungeeCord） */
    BUNGEE_TELEPORT("bungee-teleport"),

    /** 给玩家发送消息 */
    MESSAGE("message");

    private final String key;

    ActionType(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    /**
     * 根据配置字符串匹配类型，未匹配返回 null。
     */
    public static ActionType fromKey(String key) {
        for (ActionType type : values()) {
            if (type.key.equalsIgnoreCase(key)) {
                return type;
            }
        }
        return null;
    }
}