package com.victordeglon.aegisenchants.util;

import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.Bukkit;

public class AegisUtils {
    private static final NamespacedKey AEGIS_KEY = new NamespacedKey(Bukkit.getPluginManager().getPlugin("AegisEnchants"), "AegisTier");

    public static void setAegisTier(ItemStack item, int tier) {
        if (item == null) return;
        ItemMeta m = item.getItemMeta();
        if (m == null) return;
        PersistentDataContainer c = m.getPersistentDataContainer();
        c.set(AEGIS_KEY, PersistentDataType.INTEGER, tier);
        item.setItemMeta(m);
    }

    public static Integer getAegisTier(ItemStack item) {
        if (item == null) return null;
        ItemMeta m = item.getItemMeta(); if (m == null) return null;
        PersistentDataContainer c = m.getPersistentDataContainer();
        return c.has(AEGIS_KEY, PersistentDataType.INTEGER) ? c.get(AEGIS_KEY, PersistentDataType.INTEGER) : null;
    }

    public static ItemStack createEnchantBook(String enchName, int level) throws Exception {
        ItemStack book = new ItemStack(org.bukkit.Material.ENCHANTED_BOOK);
        Enchantment e = Enchantment.getByName(enchName);
        if (e == null) throw new Exception("Unknown enchant");
        org.bukkit.inventory.meta.EnchantmentStorageMeta meta = (org.bukkit.inventory.meta.EnchantmentStorageMeta) book.getItemMeta();
        meta.addStoredEnchant(e, level, true);
        book.setItemMeta(meta);
        return book;
    }

    public static boolean isAegisIllegal(ItemStack item) {
        // placeholder: if item has Aegis and also invalid enchant combination without proper tag
        Integer t = getAegisTier(item);
        if (t == null) return false;
        // currently accept all aegis-tagged items; a real check would validate ingredients
        return false;
    }

    public static void clearAegis(ItemStack item) {
        if (item == null) return;
        ItemMeta m = item.getItemMeta(); if (m == null) return;
        PersistentDataContainer c = m.getPersistentDataContainer();
        c.remove(AEGIS_KEY);
        item.setItemMeta(m);
    }
}
