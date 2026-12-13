package dev.mcrun.portals.listener;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.selection.Selection;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * 处理选取工具的点击事件，记录选区两个角点。
 *
 * @author ameessiaha
 */
public final class WandListener implements Listener {

    private final Portals plugin;

    public WandListener(Portals plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Action action = event.getAction();
        if (action != Action.LEFT_CLICK_BLOCK && action != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Player player = event.getPlayer();
        if (!player.hasPermission(Portals.PERMISSION_ADMIN)) {
            return;
        }
        if (!isWand(event.getItem())) {
            return;
        }
        Block block = event.getClickedBlock();
        if (block == null) {
            return;
        }
        event.setCancelled(true);

        Selection selection = plugin.getSelectionManager().getOrCreate(player.getUniqueId());
        if (action == Action.LEFT_CLICK_BLOCK) {
            selection.setFirstCorner(block.getLocation());
            MessageUtil.send(player, "&a已设置第一个点: &f" + formatLocation(block.getLocation()));
        } else {
            selection.setSecondCorner(block.getLocation());
            MessageUtil.send(player, "&a已设置第二个点: &f" + formatLocation(block.getLocation()));
        }
        if (selection.isComplete()) {
            MessageUtil.send(player, "&e选区已完成，可使用 &f/portal create <名称> &e创建传送门");
        }
    }

    private boolean isWand(ItemStack item) {
        if (item == null || item.getType() != Material.BLAZE_ROD) {
            return false;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }
        return meta.getPersistentDataContainer().has(plugin.getWandKey(), PersistentDataType.BYTE);
    }

    private static String formatLocation(org.bukkit.Location location) {
        return location.getBlockX() + ", " + location.getBlockY() + ", " + location.getBlockZ();
    }
}