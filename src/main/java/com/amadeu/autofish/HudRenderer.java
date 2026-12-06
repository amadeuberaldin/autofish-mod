package com.amadeu.autofish;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;

public class HudRenderer {

    private static final int COLOR_GREEN = 0xFF00FF00;
    private static final int COLOR_WHITE = 0xFFFFFFFF;
    private static final int COLOR_YELLOW = 0xFFFFFF55;
    private static final int COLOR_ORANGE = 0xFFFFAA55;
    private static final int COLOR_BACKGROUND = 0xCC000000;

    private record HudLine(String text, int color) {
    }

    public static void register() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath("autofish", "hud"),
                HudRenderer::extractRenderState
        );
    }

    private static void extractRenderState(
            GuiGraphicsExtractor context,
            DeltaTracker tickCounter) {

        Minecraft client = Minecraft.getInstance();

        if (client == null || client.player == null) return;
        if (!AutoFishConfig.get().showHud) return;

        List<HudLine> lines = switch (AutomationManager.getActiveMode()) {
            case NONE -> List.of();
            case FISHING -> getFishingLines();
            case ATTACKING -> getAttackingLines();
        };

        if (lines.isEmpty()) return;

        renderLines(context, client, lines);
    }

    private static List<HudLine> getFishingLines() {
        return List.of(
                new HudLine("AutoFish: ON", COLOR_GREEN),
                new HudLine("Peixes: " + StatsTracker.getFishCaught(), COLOR_WHITE),
                new HudLine("Raros: " + StatsTracker.getTreasureCaught(), COLOR_YELLOW),
                new HudLine("Junk: " + StatsTracker.getJunkCaught(), COLOR_ORANGE),
                new HudLine("Tempo: " + StatsTracker.getElapsedSeconds() + "s", COLOR_WHITE)
        );
    }

    private static List<HudLine> getAttackingLines() {
        return List.of(
                new HudLine("AutoAttack: ON", COLOR_GREEN),
                new HudLine("Tempo: " + AutoAttackController.getElapsedSeconds() + "s", COLOR_WHITE)
        );
    }

    private static void renderLines(
            GuiGraphicsExtractor context,
            Minecraft client,
            List<HudLine> lines) {

        int screenWidth = context.guiWidth();
        int screenHeight = context.guiHeight();

        int padding = 10;
        int lineHeight = 12;

        int maxWidth = 0;

        for (HudLine line : lines) {
            maxWidth = Math.max(
                    maxWidth,
                    client.font.width(line.text())
            );
        }

        int boxWidth = maxWidth + 10;
        int boxHeight = lineHeight * lines.size() + 8;

        int x = screenWidth - boxWidth - padding;
        int y = screenHeight - boxHeight - padding - 30;

        context.fill(
                x,
                y,
                x + boxWidth,
                y + boxHeight,
                COLOR_BACKGROUND
        );

        int textX = x + 5;
        int textY = y + 4;

        for (HudLine line : lines) {
            context.text(
                    client.font,
                    Component.literal(line.text()),
                    textX,
                    textY,
                    line.color(),
                    true
            );

            textY += lineHeight;
        }
    }
}
