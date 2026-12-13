package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.CommandSender;

/**
 * /portal remove &lt;名称&gt;：删除一个传送门的注册数据。
 *
 * @author ameessiaha
 */
public final class RemoveSubCommand implements SubCommand {

    private static final String NAME = "remove";
    private static final String USAGE = "/portal remove <名称>";
    private static final String DESCRIPTION = "删除指定传送门（不清理方块）";

    private final Portals plugin;

    public RemoveSubCommand(Portals plugin) {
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
        if (args.length < 1) {
            MessageUtil.send(sender, "&c用法: " + USAGE);
            return true;
        }
        boolean removed = plugin.getPortalManager().remove(args[0]);
        if (removed) {
            MessageUtil.send(sender, "&a已删除传送门: " + args[0] + "（方块未清理，请自行处理）");
        } else {
            MessageUtil.send(sender, "&c找不到传送门: " + args[0]);
        }
        return true;
    }
}