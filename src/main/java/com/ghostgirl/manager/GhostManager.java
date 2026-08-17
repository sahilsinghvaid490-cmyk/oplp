package com.ghostgirl.manager;

import com.ghostgirl.GhostGirlPlugin;
import org.bukkit.*;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashSet;
import java.util.Set;

public class GhostManager {
    private final GhostGirlPlugin plugin;
    private final Set<ArmorStand> ghosts = new HashSet<>();

    public GhostManager(GhostGirlPlugin plugin) {
        this.plugin = plugin;
    }

    public void spawn(Player player) {
        Location loc = findLocation(player);
        if (loc == null) return;

        ArmorStand ghost = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        ghost.setInvisible(false);
        ghost.setCustomName("§fGhost Girl");
        ghost.setCustomNameVisible(true);
        ghost.setGravity(false);
        ghost.setInvulnerable(true);
        ghost.setAI(false);

        ghosts.add(ghost);

        if (plugin.getConfig().getBoolean("effects.sound-enabled"))
            loc.getWorld().playSound(loc, Sound.AMBIENT_CAVE, 1f, 0.5f);

        if (plugin.getConfig().getBoolean("effects.particle-enabled"))
            loc.getWorld().spawnParticle(Particle.SOUL, loc, 30, 0.5, 1, 0.5);

        if (plugin.getConfig().getBoolean("effects.darkness-effect"))
            player.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 60, 0));

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            if (!ghost.isDead()) ghost.remove();
            ghosts.remove(ghost);
        }, plugin.getConfig().getInt("spawn.lifetime-seconds") * 20L);
    }

    private Location findLocation(Player p) {
        World w = p.getWorld();
        Location base = p.getLocation();
        for (int i = 0; i < plugin.getConfig().getInt("spawn.max-spawn-attempts"); i++) {
            double x = base.getX() + (Math.random()*10-5);
            double z = base.getZ() + (Math.random()*10-5);
            Location l = new Location(w, x, w.getHighestBlockYAt((int)x,(int)z)+1, z);
            if (l.getBlock().isPassable()) return l;
        }
        return null;
    }

    public void removeAll() {
        for (ArmorStand a : ghosts) {
            if (!a.isDead()) a.remove();
        }
        ghosts.clear();
    }
}