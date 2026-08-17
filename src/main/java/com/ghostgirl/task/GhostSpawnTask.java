package com.ghostgirl.task;

import com.ghostgirl.GhostGirlPlugin;
import com.ghostgirl.manager.GhostManager;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class GhostSpawnTask {
    private final GhostGirlPlugin plugin;
    private final GhostManager manager;

    public GhostSpawnTask(GhostGirlPlugin plugin, GhostManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    public void start() {
        long ticks = plugin.getConfig().getLong("spawn.interval-minutes") * 1200L;
        new BukkitRunnable() {
            public void run() {
                if (!plugin.getConfig().getBoolean("spawn.enabled")) return;
                Bukkit.getOnlinePlayers().forEach(manager::spawn);
            }
        }.runTaskTimer(plugin, ticks, ticks);
    }
}