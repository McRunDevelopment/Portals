package dev.mcrun.portals.config;

import dev.mcrun.portals.Portals;
import org.bukkit.configuration.file.FileConfiguration;

/**
 * 插件通用配置封装。
 *
 * @author ameessiaha
 */
public final class PluginConfig {

    private static final String KEY_TRIGGER_COOLDOWN = "trigger.cooldown-millis";
    private static final long DEFAULT_TRIGGER_COOLDOWN = 2000L;

    private final Portals plugin;

    private volatile long triggerCooldownMillis = DEFAULT_TRIGGER_COOLDOWN;

    public PluginConfig(Portals plugin) {
        this.plugin = plugin;
    }

    /**
     * 从 config.yml 读取配置项。
     */
    public void reload() {
        FileConfiguration config = plugin.getConfig();
        this.triggerCooldownMillis = config.getLong(KEY_TRIGGER_COOLDOWN, DEFAULT_TRIGGER_COOLDOWN);
    }

    public long getTriggerCooldownMillis() {
        return triggerCooldownMillis;
    }
}