package dev.mcrun.portals.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;

/**
 * 消息与颜色代码工具类。
 *
 * @author ameessiaha
 */
public final class MessageUtil {

    private MessageUtil() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    /**
     * 将带 {@code &} 颜色代码的字符串转换为 Adventure Component。
     *
     * @param message 原始消息，允许为 null
     * @return 已着色组件，永不为 null
     */
    public static Component colorize(String message) {
        String safe = message == null ? "" : message;
        return LegacyComponentSerializer.legacyAmpersand().deserialize(safe);
    }

    /**
     * 向命令发送者发送一条带颜色的消息。
     */
    public static void send(CommandSender sender, String message) {
        sender.sendMessage(colorize(message));
    }
}