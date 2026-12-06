package com.amadeu.autofish;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;

public final class AutomationManager {

    private AutomationManager() {
    }

    public static AutomationMode getActiveMode() {
        if (AutoFishController.isEnabled()) {
            return AutomationMode.FISHING;
        }

        if (AutoAttackController.isEnabled()) {
            return AutomationMode.ATTACKING;
        }

        return AutomationMode.NONE;
    }

    public static void toggleFishing(Minecraft client) {
        if (getActiveMode() == AutomationMode.FISHING) {
            stopAll(client);
            return;
        }

        if (!canStart(client)) return;

        stopAll(client);
        AutoFishController.toggle(client);
    }

    public static void toggleAttacking(Minecraft client) {
        if (getActiveMode() == AutomationMode.ATTACKING) {
            stopAll(client);
            return;
        }

        if (!canStart(client)) return;

        stopAll(client);
        AutoAttackController.start();
    }

    public static void stopAll(Minecraft client) {
        if (AutoFishController.isEnabled()) {
            AutoFishController.toggle(client);
        }

        AutoAttackController.stop();
    }

    private static boolean hasValidSession(Minecraft client) {
        return client != null
                && client.player != null
                && client.level != null
                && client.gameMode != null
                && client.player.isAlive()
                && !client.gameMode.isSpectator();
    }

    private static boolean hasBlockingInterface(Minecraft client) {
        if (client.gui.overlay() != null) {
            return true;
        }

        var screen = client.gui.screen();

        return screen != null
                && screen.getClass() != ChatScreen.class;
    }

    private static boolean canStart(Minecraft client) {
        return hasValidSession(client)
                && !hasBlockingInterface(client);
    }

    public static void tick(Minecraft client) {
        AutomationMode mode = getActiveMode();

        if (mode == AutomationMode.NONE) return;

        if (!hasValidSession(client)) {
            stopAll(client);
            return;
        }

        if (hasBlockingInterface(client)) return;

        switch (mode) {
            case FISHING -> AutoFishController.tick(client);
            case ATTACKING -> AutoAttackController.tick(client);
            case NONE -> {
            }
        }
    }
}
