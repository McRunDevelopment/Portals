package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.command.PortalCommand;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.CommandSender;

/**
 * /portal help：显示帮助信息。
 *
 * @author ameessiaha
 */
public final class HelpSubCommand implements SubCommand {

    private static final String NAME = "help";
    private static final String USAGE = "/portal help";
    private static final String DESCRIPTION = "显示帮助信息";

    private final PortalCommand parent;

    public HelpSubCommand(PortalCommand parent) {
        this.parent = parent;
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
        MessageUtil.send(sender, "&6==== AmeessiahaPortal 帮助 ====");
        for (SubCommand sub : parent.getSubCommands()) {
            MessageUtil.send(sender, "&e" + sub.getUsage() + " &7- " + sub.getDescription());
        }
        return true;
    }
}