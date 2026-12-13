package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.CommandSender;

/**
 * /portal reload：重新加载配置。
 *
 * @author ameessiaha
 */
public final class ReloadSubCommand implements SubCommand {

    private static final String NAME = "reload";
    private static final String USAGE = "/portal reload";
    private static final String DESCRIPTION = "重新加载配置文件";

    private final Portals plugin;

    public ReloadSubCommand(Portals plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public String getUsage() {
        return USAGE;
    }

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public boolean execute(CommandSender sender, String[] args) {
        plugin.reloadPlugin();
        MessageUtil.send(sender, "&a配置已重新加载，共加载 "
                + plugin.getPortalManager().size() + " 个传送门");
        return true;
    }
}