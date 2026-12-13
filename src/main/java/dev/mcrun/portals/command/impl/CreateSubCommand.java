package dev.mcrun.portals.command.impl;

import dev.mcrun.portals.Portals;
import dev.mcrun.portals.command.SubCommand;
import dev.mcrun.portals.portal.BlockBox;
import dev.mcrun.portals.portal.PortalBuilder;
import dev.mcrun.portals.portal.PortalRegion;
import dev.mcrun.portals.selection.Selection;
import dev.mcrun.portals.util.MessageUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * /portal create &lt;名称&gt;：使用当前选区创建末地传送门。
 *
 * @author ameessiaha
 */
public final class CreateSubCommand implements SubCommand {

    private static final String NAME = "create";
    private static final String USAGE = "/portal create <名称>";
    private static final String DESCRIPTION = "使用当前选区创建末地传送门";
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{1,32}$");
    private static final long MAX_VOLUME = 32768L;
    private static final String CONFIG_DEFAULT_ACTIONS = "default-actions";

    private final Portals plugin;

    public CreateSubCommand(Portals plugin) {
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
        if (args.length < 1) {
            MessageUtil.send(sender, "&c用法: " + USAGE);
            return true;
        }
        String portalName = args[0];
        if (!NAME_PATTERN.matcher(portalName).matches()) {
            MessageUtil.send(sender, "&c名称只能包含字母、数字、下划线或短横线，长度 1-32");
            return true;
        }
        if (plugin.getPortalManager().exists(portalName)) {
            MessageUtil.send(sender, "&c已存在同名传送门: " + portalName);
            return true;
        }
        Selection selection = plugin.getSelectionManager().find(player.getUniqueId()).orElse(null);
        if (selection == null || !selection.isComplete()) {
            MessageUtil.send(sender, "&c请先使用选取工具设置两个点");
            return true;
        }
        BlockBox box = selection.toBlockBox();
        if (box.getVolume() > MAX_VOLUME) {
            MessageUtil.send(sender, "&c选区过大，最多允许 " + MAX_VOLUME + " 个方块");
            return true;
        }

        long start = System.currentTimeMillis();
        int changed;
        try {
            changed = PortalBuilder.fillEndPortal(box);
        } catch (RuntimeException e) {
            plugin.getLogger().log(java.util.logging.Level.SEVERE, "填充传送门方块失败", e);
            MessageUtil.send(sender, "&c创建失败，请查看控制台日志");
            return true;
        }

        List<Map<?, ?>> rawActions = plugin.getConfig().getMapList(CONFIG_DEFAULT_ACTIONS);
        PortalRegion region = new PortalRegion(
                portalName,
                box,
                plugin.getActionFactory().createAll(rawActions),
                rawActions
        );
        plugin.getPortalManager().register(region);
        long cost = System.currentTimeMillis() - start;

        MessageUtil.send(sender, "&a传送门 &f" + portalName + " &a创建成功，"
                + "填充方块 &f" + changed + " &a个，耗时 &f" + cost + "ms");
        return true;
    }
}