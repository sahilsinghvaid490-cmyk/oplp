package com.ghostgirl;

import com.ghostgirl.command.GhostGirlCommand;
import com.ghostgirl.listener.PluginListener;
import com.ghostgirl.manager.GhostManager;
import com.ghostgirl.task.GhostSpawnTask;
import org.bukkit.plugin.java.JavaPlugin;

public class GhostGirlPlugin extends JavaPlugin {
    private GhostManager ghostManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        ghostManager = new GhostManager(this);

        GhostGirlCommand command = new GhostGirlCommand(this);
        getCommand("ghostgirl").setExecutor(command);
        getCommand("ghostgirl").setTabCompleter(command);

        getServer().getPluginManager().registerEvents(new PluginListener(ghostManager), this);

        new GhostSpawnTask(this, ghostManager).start();
    }

    @Override
    public void onDisable() {
        if (ghostManager != null) {
            ghostManager.removeAll();
        }
    }

    public GhostManager getGhostManager() {
        return ghostManager;
    }
}