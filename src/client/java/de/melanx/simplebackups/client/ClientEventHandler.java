/*
 * Modified by the Simple Backups Fabric project in 2026.
 * This file was adapted from upstream SimpleBackups for the Fabric platform.
 */
package de.melanx.simplebackups.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class ClientEventHandler {

    private static final MutableComponent COMPONENT = new TranslatableComponent("simplebackups.backups_paused").withStyle(ChatFormatting.RED);
    private static boolean isPaused = false;

    public static void setPaused(boolean paused) {
        isPaused = paused;
    }

    public static boolean isPaused() {
        return isPaused;
    }

    public static void register() {
        HudRenderCallback.EVENT.register(ClientEventHandler::onRenderText);
    }

    private static void onRenderText(PoseStack poseStack, float tickDelta) {
        if (!isPaused) {
            return;
        }

        poseStack.pushPose();
        GuiComponent.fill(poseStack, 3, 3, 20, 20, 0);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        GuiComponent.drawString(poseStack, Minecraft.getInstance().font, COMPONENT, 3, 3, 0);
        RenderSystem.disableBlend();
        poseStack.popPose();
    }
}