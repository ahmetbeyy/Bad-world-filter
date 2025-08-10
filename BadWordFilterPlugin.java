package com.example.badwordfilter;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class BadWordFilterPlugin extends JavaPlugin {

    private final Set<String> bannedWords = new HashSet<>();

    @Override
    public void onEnable() {
        // Save the default config if it does not exist.
        saveDefaultConfig();
        // Load banned words from the config.
        loadBannedWords();
        // Register chat listener.
        getServer().getPluginManager().registerEvents(new ChatListener(this), this);
        getLogger().info("BadWordFilter etkinleştirildi.");
    }

    @Override
    public void onDisable() {
        getLogger().info("BadWordFilter devre dışı bırakılıyor.");
    }

    public void loadBannedWords() {
        bannedWords.clear();
        FileConfiguration config = getConfig();
        List<String> list = config.getStringList("banned-words");
        for (String word : list) {
            if (word != null) {
                bannedWords.add(word.toLowerCase());
            }
        }
    }

    public boolean containsBannedWord(String message) {
        for (String word : bannedWords) {
            if (message.contains(word)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("badwordfilterreload")) {
            if (!sender.hasPermission("badwordfilter.reload")) {
                sender.sendMessage(Component.text("Bu komutu kullanmak için izniniz yok.", NamedTextColor.RED));
                return true;
            }
            reloadConfig();
            loadBannedWords();
            sender.sendMessage(Component.text("Yasaklı kelime listesi yeniden yüklendi.", NamedTextColor.GREEN));
            return true;
        }
        return false;
    }
}