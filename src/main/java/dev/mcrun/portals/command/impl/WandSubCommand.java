package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

/**
 * /portal wand：给予玩家选区工具。
 *
 * @author ameessiaha
 */
public final class WandSubCommand implements SubCommand {

    private static final String NAME = "wand";
    private static final String USAGE = "/portal wand";
    private static final String DESCRIPTION = "获取区域选取工具";

    private final Portals plugin;

    public WandSubCommand(Portals plugin) {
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
        if (!(sender instanceof Player player)) {
            MessageUtil.send(sender, "&c该命令只能由玩家执行");
            return true;
        }
        player.getInventory().addItem(createWand());
        MessageUtil.send(player, "&a已获得区域选取工具");
        return true;
    }

    private ItemStack createWand() {
        ItemStack item = new ItemStack(Material.BLAZE_ROD);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(MessageUtil.colorize("&6区域选取工具"));
            meta.lore(List.of(
                    MessageUtil.colorize("&7左键点击方块：设置第一个点"),
                    MessageUtil.colorize("&7右键点击方块：设置第二个点")
            ));
            meta.getPersistentDataContainer().set(plugin.getWandKey(), PersistentDataType.BYTE, (byte) 1);
            item.setItemMeta(meta);
        }
        return item;
    }
}