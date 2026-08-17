package com.ghostgirl.command;

import com.ghostgirl.GhostGirlPlugin;
import org.bukkit.command.*;

import java.util.List;

public class GhostGirlCommand implements CommandExecutor, TabCompleter {
    private final GhostGirlPlugin plugin;

    public GhostGirlCommand(GhostGirlPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("ghostgirl.admin")) return true;
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage(plugin.getConfig().getString("messages.reload-success"));
            return true;
        }
        sender.sendMessage("GhostGirl enabled.");
        return true;
    }

    public List<String> onTabComplete(CommandSender s, Command c, String l, String[] a) {
        return a.length == 1 ? List.of("reload") : List.of();
    }
}