package dev.mcrun.portals.portal;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

/**
 * 用于根据选区填充末地传送门方块（{@link Material#END_PORTAL}）。
 *
 * @author ameessiaha
 */
public final class PortalBuilder {

    private PortalBuilder() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    /**
     * 将指定区域内的方块替换为末地传送门方块（无物理更新，性能更好）。
     *
     * @param box 目标区域
     * @return 实际被替换的方块数量
     * @throws IllegalStateException 世界不存在时抛出
     */
    public static int fillEndPortal(BlockBox box) {
        World world = Bukkit.getWorld(box.getWorldName());
        if (world == null) {
            throw new IllegalStateException("世界不存在: " + box.getWorldName());
        }
        int changed = 0;
        for (int x = box.getMinX(); x <= box.getMaxX(); x++) {
            for (int y = box.getMinY(); y <= box.getMaxY(); y++) {
                for (int z = box.getMinZ(); z <= box.getMaxZ(); z++) {
                    Block block = world.getBlockAt(x, y, z);
                    if (block.getType() == Material.END_PORTAL) {
                        continue;
                    }
                    block.setType(Material.END_PORTAL, false);
                    changed++;
                }
            }
        }
        return changed;
    }
}