package com.victordeglon.aegisenchants.listeners;

import com.victordeglon.aegisenchants.AegisEnchants;
import com.victordeglon.aegisenchants.ConfigManager;
import com.victordeglon.aegisenchants.EnchantManager;
import com.victordeglon.aegisenchants.util.AegisUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Beacon;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class ForgeListener implements Listener {
    private final AegisEnchants plugin;
    private final ConfigManager cfg;
    private final EnchantManager ench;
    private final java.util.Map<UUID, Long> cooldowns = new java.util.HashMap<>();

    public ForgeListener(AegisEnchants plugin, ConfigManager cfg, EnchantManager ench) { this.plugin = plugin; this.cfg = cfg; this.ench = ench; }

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Block b = e.getClickedBlock();
        if (b == null) return;
        if (b.getType() == Material.ENCHANTING_TABLE) {
            Player p = e.getPlayer();
            // check for beacon within range
            int range = cfg.getConfig().getInt("aegis.beacon_range", 5);
            boolean hasBeacon = false;
            for (int x=-range;x<=range;x++) for (int y=-range;y<=range;y++) for (int z=-range;z<=range;z++){
                Block nb = b.getRelative(x,y,z);
                if (nb.getType() == Material.BEACON) { hasBeacon = true; break; }
            }
            if (!hasBeacon) { p.sendMessage("Aegis forge requires a beacon nearby"); return; }

            // check cooldown
            long now = System.currentTimeMillis();
            UUID id = p.getUniqueId();
            long cd = cfg.getConfig().getLong("aegis.recipe.cooldown_seconds", 86400L) * 1000L;
            if (cooldowns.containsKey(id) && now - cooldowns.get(id) < cd) { p.sendMessage("Aegis forge is on cooldown"); return; }

            // check helmet to convert
            ItemStack helm = p.getInventory().getHelmet();
            if (helm == null) { p.sendMessage("Wear the armor piece to forge"); return; }

            // consume simple ingredient: nether star example
            int needStars = cfg.getConfig().getInt("aegis.recipe.ingredients.nether_star", 1);
            if (!p.getInventory().contains(Material.NETHER_STAR, needStars)) { p.sendMessage("Missing required ingredients (nether star)"); return; }
            p.getInventory().removeItem(new ItemStack(Material.NETHER_STAR, needStars));
            AegisUtils.setAegisTier(helm, 1);
            p.getInventory().setHelmet(helm);
            cooldowns.put(id, now);
            p.sendMessage("Your armor has been Aegis-enabled (tier 1)");
        }
    }
}
