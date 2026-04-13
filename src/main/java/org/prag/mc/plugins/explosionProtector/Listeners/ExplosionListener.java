package org.prag.mc.plugins.explosionProtector.Listeners;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.prag.mc.plugins.explosionProtector.Config.ExplosionProtectorConfig;
import org.prag.mc.plugins.explosionProtector.ExplosionProtector;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExplosionListener implements Listener {

    private final ExplosionProtector plugin;
    private final ExplosionProtectorConfig config;

    public ExplosionListener(ExplosionProtector plugin) {
        this.plugin = plugin;
        this.config = plugin.getExplosionProtectorConfig();
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        handleExplosion(event.blockList(), event.getLocation());
        event.setYield(0);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        handleExplosion(event.blockList(), event.getExplodedBlockState().getLocation());
        event.setYield(0);
    }

    private void handleExplosion(List<Block> blockList, Location center) {
        List<BlockState> blocksToRestore = new ArrayList<>();

        for (Block block : blockList) {
            if (isIgnored(block.getType()))
                continue;

            blocksToRestore.add(block.getState());
        }

        blocksToRestore.sort(Comparator.comparingDouble(state ->
                state.getLocation().distanceSquared(center) * -1
        ));

        new BukkitRunnable() {
            int index = 0;

            @Override
            public void run() {
                if (index >= blocksToRestore.size()) {
                    this.cancel();
                    return;
                }

                BlockState state = blocksToRestore.get(index);
                state.update(true, false);
                state.getWorld().spawnParticle(Particle.BLOCK_CRUMBLE, state.getLocation().add(0.5, 0.5, 0.5), 5, state.getBlockData());

                index++;
            }
        }.runTaskTimer(plugin, config.getStartDelayTicks(), config.getIntervalTicks());
    }

    private boolean isIgnored(Material material) {
        return material == Material.AIR ||
                material == Material.TNT ||
                material == Material.NETHER_PORTAL ||
                material == Material.END_PORTAL;
    }
}