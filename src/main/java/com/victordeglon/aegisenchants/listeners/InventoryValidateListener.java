package com.victordeglon.aegisenchants.listeners;

import com.victordeglon.aegisenchants.ConfigManager;
import com.victordeglon.aegisenchants.EnchantManager;
import com.victordeglon.aegisenchants.util.AegisUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class InventoryValidateListener implements Listener {
    private final ConfigManager cfg;
    private final EnchantManager ench;

    public InventoryValidateListener(ConfigManager cfg, EnchantManager ench) { this.cfg = cfg; this.ench = ench; }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        validateAll(e.getPlayer());
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (e.getWhoClicked() instanceof Player) validateAll((Player) e.getWhoClicked());
    }

    private void validateAll(Player p) {
        for (ItemStack it : p.getInventory().getContents()) {
            if (it == null) continue;
            if (AegisUtils.isAegisIllegal(it)) {
                // strip illegal aegis tag
                AegisUtils.clearAegis(it);
                p.sendMessage("Removed invalid Aegis tag from item for safety");
            }
        }
    }
}
