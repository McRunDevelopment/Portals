package dev.mcrun.portals;

import dev.mcrun.portals.action.ActionFactory;
import dev.mcrun.portals.command.PortalCommand;
import dev.mcrun.portals.config.PluginConfig;
import dev.mcrun.portals.listener.PortalTriggerListener;
import dev.mcrun.portals.listener.WandListener;
import dev.mcrun.portals.portal.PortalManager;
import dev.mcrun.portals.selection.SelectionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * 插件主类，负责组装各功能模块并注册命令与监听器。
 *
 * @author ameessiaha
 */
public final class Portals extends JavaPlugin {

    /** 管理员权限节点 */
    public static final String PERMISSION_ADMIN = "ameessiaha.portal.admin";

    /** BungeeCord 插件消息通道名 */
    public static final String BUNGEE_CHANNEL = "BungeeCord";

    private NamespacedKey wandKey;
    private PluginConfig pluginConfig;
    private SelectionManager selectionManager;
    private ActionFactory actionFactory;
    private PortalManager portalManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.wandKey = new NamespacedKey(this, "selection_wand");
        this.pluginConfig = new PluginConfig(this);
        this.selectionManager = new SelectionManager();
        this.actionFactory = new ActionFactory(this);
        this.portalManager = new PortalManager(this);

        this.pluginConfig.reload();
        this.portalManager.reload();

        getServer().getMessenger().registerOutgoingPluginChannel(this, BUNGEE_CHANNEL);

        PluginCommand pluginCommand = getCommand("portal");
        if (pluginCommand == null) {
            getLogger().severe("无法获取 /portal 命令注册信息，插件即将停用");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        PortalCommand portalCommand = new PortalCommand(this);
        pluginCommand.setExecutor(portalCommand);
        pluginCommand.setTabCompleter(portalCommand);

        getServer().getPluginManager().registerEvents(new WandListener(this), this);
        getServer().getPluginManager().registerEvents(new PortalTriggerListener(this), this);

        getLogger().info("AmeessiahaPortal 已启用，共加载 " + portalManager.size() + " 个传送门");
    }

    @Override
    public void onDisable() {
        getServer().getMessenger().unregisterOutgoingPluginChannel(this, BUNGEE_CHANNEL);
        getLogger().info("AmeessiahaPortal 已停用");
    }

    /**
     * 重新加载配置与传送门数据。
     */
    public void reloadPlugin() {
        reloadConfig();
        pluginConfig.reload();
        portalManager.reload();
    }

    public NamespacedKey getWandKey() {
        return wandKey;
    }

    public PluginConfig getPluginConfig() {
        return pluginConfig;
    }

    public SelectionManager getSelectionManager() {
        return selectionManager;
    }

    public ActionFactory getActionFactory() {
        return actionFactory;
    }

    public PortalManager getPortalManager() {
        return portalManager;
    }
}