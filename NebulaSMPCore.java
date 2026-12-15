package com.nebulasmp.core;

import com.nebulasmp.core.combat.CombatManager;
import com.nebulasmp.core.economy.EconomyManager;
import com.nebulasmp.core.shop.ShopManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class NebulaSMPCore extends JavaPlugin {
    private EconomyManager economy;
    private CombatManager combat;
    private ShopManager shops;

    @Override public void onEnable() {
        saveDefaultConfig();
        economy = new EconomyManager(this);
        combat = new CombatManager(this);
        shops = new ShopManager(this, economy);
        getServer().getPluginManager().registerEvents(combat, this);
        getServer().getPluginManager().registerEvents(shops, this);
        getCommand("shop").setExecutor(shops);
        getCommand("gemshop").setExecutor(shops);
        getCommand("worth").setExecutor(shops);
        getCommand("sell").setExecutor(shops);
        getCommand("nebula").setExecutor(this);
        getLogger().info("NebulaSMPCore alpha enabled. Vault economy: " + economy.isAvailable());
    }

    @Override public void onDisable() {
        if (combat != null) combat.shutdown();
    }

    public String msg(String key) {
        String raw = getConfig().getString("messages." + key, "");
        return ChatColor.translateAlternateColorCodes('&', raw.replace("%prefix%", getConfig().getString("messages.prefix", "")));
    }

    @Override public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("nebula")) return false;
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("nebulasmp.admin")) { sender.sendMessage(ChatColor.RED + "No permission."); return true; }
            reloadConfig();
            sender.sendMessage(ChatColor.LIGHT_PURPLE + "NebulaSMPCore config reloaded.");
            return true;
        }
        sender.sendMessage(ChatColor.DARK_PURPLE + "NebulaSMPCore " + getDescription().getVersion() + ChatColor.GRAY + " | Paper 26.3");
        return true;
    }
}
