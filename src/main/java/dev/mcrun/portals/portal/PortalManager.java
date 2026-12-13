package dev.mcrun.portals.portal;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.action.Action;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/**
 * 传送门注册表：负责加载、注册、查询和持久化。
 *
 * @author ameessiaha
 */
public final class PortalManager {

    private static final String ROOT_PATH = "portals";

    private final Portals plugin;
    private final Map<String, PortalRegion> regions = new ConcurrentHashMap<>();

    public PortalManager(Portals plugin) {
        this.plugin = plugin;
    }

    /**
     * 从配置中重新加载全部传送门。
     */
    public void reload() {
        regions.clear();
        ConfigurationSection root = plugin.getConfig().getConfigurationSection(ROOT_PATH);
        if (root == null) {
            return;
        }
        for (String name : root.getKeys(false)) {
            ConfigurationSection section = root.getConfigurationSection(name);
            if (section == null) {
                continue;
            }
            try {
                regions.put(name, loadRegion(name, section));
            } catch (RuntimeException e) {
                plugin.getLogger().log(Level.WARNING, "加载传送门失败: " + name, e);
            }
        }
    }

    private PortalRegion loadRegion(String name, ConfigurationSection section) {
        String worldName = section.getString(PortalRegion.KEY_WORLD);
        if (worldName == null || worldName.isBlank()) {
            throw new IllegalArgumentException("缺少 " + PortalRegion.KEY_WORLD + " 字段");
        }
        BlockBox box = new BlockBox(
                worldName,
                section.getInt(PortalRegion.KEY_MIN_X),
                section.getInt(PortalRegion.KEY_MIN_Y),
                section.getInt(PortalRegion.KEY_MIN_Z),
                section.getInt(PortalRegion.KEY_MAX_X),
                section.getInt(PortalRegion.KEY_MAX_Y),
                section.getInt(PortalRegion.KEY_MAX_Z)
        );
        List<Map<?, ?>> rawActions = section.getMapList(PortalRegion.KEY_ACTIONS);
        List<Action> actions = plugin.getActionFactory().createAll(rawActions);
        return new PortalRegion(name, box, actions, rawActions);
    }

    /**
     * 注册一个传送门并立即持久化到 config.yml。
     */
    public void register(PortalRegion region) {
        regions.put(region.getName(), region);
        persist(region);
    }

    private void persist(PortalRegion region) {
        ConfigurationSection section = plugin.getConfig().createSection(ROOT_PATH + "." + region.getName());
        region.writeTo(section);
        plugin.saveConfig();
    }

    /**
     * 删除指定名称的传送门。
     *
     * @return 是否存在并删除成功
     */
    public boolean remove(String name) {
        PortalRegion removed = regions.remove(name);
        if (removed == null) {
            return false;
        }
        plugin.getConfig().set(ROOT_PATH + "." + name, null);
        plugin.saveConfig();
        return true;
    }

    public boolean exists(String name) {
        return regions.containsKey(name);
    }

    /**
     * 根据位置查找所在传送门。
     */
    public Optional<PortalRegion> findByLocation(Location location) {
        for (PortalRegion region : regions.values()) {
            if (region.contains(location)) {
                return Optional.of(region);
            }
        }
        return Optional.empty();
    }

    public Collection<PortalRegion> all() {
        return Collections.unmodifiableCollection(regions.values());
    }

    public int size() {
        return regions.size();
    }
}