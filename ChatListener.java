package com.example.badwordfilter;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.scheduler.BukkitScheduler;

public final class ChatListener implements Listener {
    private final BadWordFilterPlugin plugin;

    public ChatListener(BadWordFilterPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {

        String plainMessage = PlainTextComponentSerializer.plainText().serialize(event.message()).toLowerCase();

        if (plugin.containsBannedWord(plainMessage)) {

            event.setCancelled(true);

            Player player = event.getPlayer();

            BukkitScheduler scheduler = plugin.getServer().getScheduler();
            scheduler.runTask(plugin, () -> {
                player.sendMessage(Component.text("Lütfen yasaklı kelimeleri kullanma!", NamedTextColor.RED));
            });
        }
    }
}