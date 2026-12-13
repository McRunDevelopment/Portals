package dev.mcrun.portals.command;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.impl.CreateSubCommand;
import dev.mcrun.portals.command.impl.HelpSubCommand;
import dev.mcrun.portals.command.impl.ListSubCommand;
import dev.mcrun.portals.command.impl.ReloadSubCommand;
import dev.mcrun.portals.command.impl.RemoveSubCommand;
import dev.mcrun.portals.command.impl.WandSubCommand;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * /portal 命令分发器。
 *
 * @author ameessiaha
 */
public final class PortalCommand implements TabExecutor {

    private final Map<String, SubCommand> subCommands = new LinkedHashMap<>();

    public PortalCommand(Portals plugin) {
        register(new WandSubCommand(plugin));
        register(new CreateSubCommand(plugin));
        register(new RemoveSubCommand(plugin));
        register(new ListSubCommand(plugin));
        register(new ReloadSubCommand(plugin));
        register(new HelpSubCommand(this));
    }

    private void register(SubCommand subCommand) {
        subCommands.put(subCommand.getName().toLowerCase(Locale.ROOT), subCommand);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission(Portals.PERMISSION_ADMIN)) {
            MessageUtil.send(sender, "&c你没有权限执行该命令");
            return true;
        }
        if (args.length == 0) {
            MessageUtil.send(sender, "&e使用 &f/portal help &e查看帮助");
            return true;
        }
        SubCommand subCommand = subCommands.get(args[0].toLowerCase(Locale.ROOT));
        if (subCommand == null) {
            MessageUtil.send(sender, "&c未知的子命令: " + args[0]);
            return true;
        }
        return subCommand.execute(sender, Arrays.copyOfRange(args, 1, args.length));
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            String prefix = args[0].toLowerCase(Locale.ROOT);
            return subCommands.keySet().stream()
                    .filter(name -> name.startsWith(prefix))
                    .sorted()
                    .toList();
        }
        SubCommand subCommand = subCommands.get(args[0].toLowerCase(Locale.ROOT));
        if (subCommand == null) {
            return Collections.emptyList();
        }
        return subCommand.tabComplete(sender, Arrays.copyOfRange(args, 1, args.length));
    }

    public Collection<SubCommand> getSubCommands() {
        return Collections.unmodifiableCollection(subCommands.values());
    }
}