package dev.mcrun.portals.listener;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.portal.PortalRegion;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 监听玩家移动进入传送门区域，触发对应 Action。
 *
 * <p>同时拦截原版末地传送门行为，避免玩家被传送到末地。
 *
 * @author ameessiaha
 */
public final class PortalTriggerListener implements Listener {

    private final Portals plugin;
    private final Map<UUID, Long> cooldowns = new ConcurrentHashMap<>();

    public PortalTriggerListener(Portals plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onPlayerMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();
        if (!isBlockChanged(from, to)) {
            return;
        }
        Optional<PortalRegion> target = plugin.getPortalManager().findByLocation(to);
        if (target.isEmpty()) {
            return;
        }
        Optional<PortalRegion> origin = plugin.getPortalManager().findByLocation(from);
        if (origin.isPresent() && origin.get().getName().equals(target.get().getName())) {
            return;
        }
        tryTrigger(event.getPlayer(), target.get());
    }

    /**
     * 拦截原版末地传送门传送，改为触发插件注册的 Action。
     */
    @EventHandler(ignoreCancelled = true)
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (event.getCause() != PlayerTeleportEvent.TeleportCause.END_PORTAL) {
            return;
        }
        Optional<PortalRegion> region = plugin.getPortalManager().findByLocation(event.getFrom());
        if (region.isEmpty()) {
            return;
        }
        event.setCancelled(true);
        tryTrigger(event.getPlayer(), region.get());
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        cooldowns.remove(event.getPlayer().getUniqueId());
    }

    private void tryTrigger(Player player, PortalRegion region) {
        if (!tryAcquireCooldown(player.getUniqueId())) {
            return;
        }
        region.trigger(plugin, player);
    }

    private boolean tryAcquireCooldown(UUID playerId) {
        long now = System.currentTimeMillis();
        long cooldown = plugin.getPluginConfig().getTriggerCooldownMillis();
        Long last = cooldowns.get(playerId);
        if (last != null && now - last < cooldown) {
            return false;
        }
        cooldowns.put(playerId, now);
        return true;
    }

    private static boolean isBlockChanged(Location from, Location to) {
        return from.getBlockX() != to.getBlockX()
                || from.getBlockY() != to.getBlockY()
                || from.getBlockZ() != to.getBlockZ()
                || !java.util.Objects.equals(from.getWorld(), to.getWorld());
    }
}