package com.victordeglon.aegisenchants.listeners;

import com.victordeglon.aegisenchants.ConfigManager;
import com.victordeglon.aegisenchants.EnchantManager;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class DamageListener implements Listener {
    private final ConfigManager cfg;
    private final EnchantManager ench;

    public DamageListener(ConfigManager cfg, EnchantManager ench) { this.cfg = cfg; this.ench = ench; }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent e) {
        Entity damager = e.getDamager();
        Entity target = e.getEntity();
        boolean isPvp = (damager instanceof Player) && (target instanceof Player);

        if (damager instanceof Player) {
            Player p = (Player) damager;
            ItemStack w = p.getInventory().getItemInMainHand();
            if (w != null) {
                int sharp = getLevelByMatch(w, "sharp");
                double extra = ench.computeSharpnessExtraDamage(sharp, isPvp);
                if (extra > 0) {
                    e.setDamage(e.getDamage() + extra);
                }
            }
        }

        if (target instanceof Player) {
            Player player = (Player) target;
            double totalExtraReduction = 0.0;
            for (ItemStack armor : player.getInventory().getArmorContents()) {
                if (armor == null) continue;
                int prot = getLevelByMatch(armor, "protect");
                double extra = ench.computeProtectionReductionFromExtra(prot, isPvp);
                totalExtraReduction += extra;
            }
            // cap with config
            double cap = cfg.getMaxCombinedPvpReduction();
            if (isPvp) totalExtraReduction = Math.min(totalExtraReduction, cap);
            if (totalExtraReduction > 0) {
                double newDamage = e.getDamage() * (1.0 - totalExtraReduction);
                e.setDamage(Math.max(0, newDamage));
            }
        }
    }

    private int getLevelByMatch(ItemStack item, String match) {
        if (item == null) return 0;
        for (Enchantment e : item.getEnchantments().keySet()) {
            String key = "";
            try { key = e.getKey().getKey(); } catch (Throwable t) { try { key = e.getName(); } catch (Throwable t2) { key = e.toString(); } }
            if (key == null) continue;
            if (key.toLowerCase().contains(match)) return item.getEnchantmentLevel(e);
        }
        return 0;
    }
}
