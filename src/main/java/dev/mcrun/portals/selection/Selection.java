package dev.mcrun.portals.selection;

import dev.mcrun.portals.portal.BlockBox;
import org.bukkit.Location;

import java.util.Objects;

/**
 * 单个玩家的长方体选区。
 *
 * @author ameessiaha
 */
public final class Selection {

    private Location firstCorner;
    private Location secondCorner;

    public void setFirstCorner(Location location) {
        this.firstCorner = location.clone();
    }

    public void setSecondCorner(Location location) {
        this.secondCorner = location.clone();
    }

    public Location getFirstCorner() {
        return firstCorner;
    }

    public Location getSecondCorner() {
        return secondCorner;
    }

    /**
     * 判断选区是否完整（两个角点都设置，且处于同一世界）。
     */
    public boolean isComplete() {
        return firstCorner != null
                && secondCorner != null
                && firstCorner.getWorld() != null
                && Objects.equals(firstCorner.getWorld(), secondCorner.getWorld());
    }

    /**
     * 转换为不可变长方体区域。
     *
     * @throws IllegalStateException 选区未完成时抛出
     */
    public BlockBox toBlockBox() {
        if (!isComplete()) {
            throw new IllegalStateException("选区尚未完成");
        }
        return new BlockBox(
                firstCorner.getWorld().getName(),
                firstCorner.getBlockX(), firstCorner.getBlockY(), firstCorner.getBlockZ(),
                secondCorner.getBlockX(), secondCorner.getBlockY(), secondCorner.getBlockZ()
        );
    }
}