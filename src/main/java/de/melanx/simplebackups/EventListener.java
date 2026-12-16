/*
 * Modified by the Simple Backups Fabric project in 2026.
 * This file was adapted from upstream SimpleBackups for the Fabric platform.
 */
package de.melanx.simplebackups;

import de.melanx.simplebackups.commands.BackupCommand;
import de.melanx.simplebackups.commands.MergeCommand;
import de.melanx.simplebackups.commands.PauseCommand;
import de.melanx.simplebackups.network.SimpleNetwork;
import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;

public class EventListener {

    private boolean doBackup;

    public static void register() {
        EventListener listener = new EventListener();
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated) ->
                dispatcher.register(Commands.literal(SimpleBackups.MODID)
                        .requires(stack -> ServerConfig.commandsCheatsDisabled() || stack.hasPermission(2))
                        .then(BackupCommand.register())
                        .then(MergeCommand.register())
                        .then(PauseCommand.register())));
        ServerTickEvents.END_SERVER_TICK.register(listener::onServerTick);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (ConfigHandler.isEnabled()) {
                SimpleNetwork.pause(handler.player, BackupData.get(server).isPaused());
            }
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            // Fabric may fire this callback before removing the departing player.
            listener.doBackup = server.getPlayerList().getPlayers().stream().noneMatch(player -> player != handler.player);
        });
    }

    private void onServerTick(MinecraftServer server) {
        if (server.overworld().getGameTime() % 20 != 0 || (server.getPlayerList().getPlayers().isEmpty() && !this.doBackup)) {
            return;
        }

        this.doBackup = false;
        if (BackupThread.tryCreateBackup(server)) {
            SimpleBackups.LOGGER.info("Backup done.");
        }
    }
}
