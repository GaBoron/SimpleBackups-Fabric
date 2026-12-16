/*
 * Modified by the Simple Backups Fabric project in 2026.
 * This file was adapted from upstream SimpleBackups for the Fabric platform.
 */
package de.melanx.simplebackups.compat;

import de.melanx.simplebackups.SimpleBackups;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

public class Mc2DiscordCompat {

    public static void announce(Component text) {
        if (!isLoaded()) {
            return;
        }

        try {
            Class<?> api = Class.forName("ml.denisd3d.mc2discord.core.Mc2Discord");
            Object instance = api.getField("INSTANCE").get(null);
            Object manager = api.getField("messageManager").get(instance);
            manager.getClass().getMethod("sendInfoMessage", String.class).invoke(manager, text.getString());
        } catch (ReflectiveOperationException | LinkageError e) {
            SimpleBackups.LOGGER.warn("Mc2Discord is installed, but its announcement API is unavailable", e);
        }
    }

    public static boolean isLoaded() {
        return FabricLoader.getInstance().isModLoaded("mc2discord");
    }
}
