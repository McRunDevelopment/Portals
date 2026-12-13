package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.portal.PortalRegion;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.CommandSender;

import java.util.Collection;

/**
 * /portal list：列出全部传送门。
 *
 * @author ameessiaha
 */
public final class ListSubCommand implements SubCommand {

    private static final String NAME = "list";
    private static final String USAGE = "/portal list";
    private static final String DESCRIPTION = "列出全部传送门";

    private final Portals plugin;

    public ListSubCommand(Portals plugin) {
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
        Collection<PortalRegion> regions = plugin.getPortalManager().all();
        if (regions.isEmpty()) {
            MessageUtil.send(sender, "&e当前没有任何传送门");
            return true;
        }
        MessageUtil.send(sender, "&6共 &e" + regions.size() + " &6个传送门：");
        for (PortalRegion region : regions) {
            MessageUtil.send(sender, " &7- &f" + region.getName()
                    + " &7(" + region.getBox().getWorldName() + ")");
        }
        return true;
    }
}