package dev.mcrun.portals.action.impl;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import dev.mcrun.portals.Portals;
import dev.mcrun.portals.action.Action;
import dev.mcrun.portals.action.ActionContext;
import dev.mcrun.portals.action.ActionType;
import dev.mcrun.portals.util.MessageUtil;

/**
 * 通过 BungeeCord 插件消息通道将玩家传送至指定子服。
 *
 * <p>需要在 spigot.yml / paper-global.yml 中开启 bungeeCord 支持。
 *
 * @author ameessiaha
 */
public final class BungeeTeleportAction implements Action {

    private static final String CONNECT_SUB_CHANNEL = "Connect";

    private final Portals plugin;
    private final String serverName;
    private final String message;

    public BungeeTeleportAction(Portals plugin, String serverName, String message) {
        this.plugin = plugin;
        this.serverName = serverName;
        this.message = message;
    }

    @Override
    public String getType() {
        return ActionType.BUNGEE_TELEPORT.getKey();
    }

    @Override
    public void execute(ActionContext context) {
        if (message != null && !message.isBlank()) {
            MessageUtil.send(context.getPlayer(), message);
        }
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF(CONNECT_SUB_CHANNEL);
        out.writeUTF(serverName);
        context.getPlayer().sendPluginMessage(plugin, Portals.BUNGEE_CHANNEL, out.toByteArray());
    }
}