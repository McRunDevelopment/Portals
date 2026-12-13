package dev.mcrun.portals.command;

import org.bukkit.command.CommandSender;

import java.util.Collections;
import java.util.List;

/**
 * 子命令接口。
 *
 * @author ameessiaha
 */
public interface SubCommand {

    String getName();

    String getUsage();

    String getDescription();

    boolean execute(CommandSender sender, String[] args);

    default List<String> tabComplete(CommandSender sender, String[] args) {
        return Collections.emptyList();
    }
}