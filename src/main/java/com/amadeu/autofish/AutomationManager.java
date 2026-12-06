package com.amadeu.autofish;

import net.minecraft.client.Minecraft;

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

        stopAll(client);

        if (!canStart(client)) return;

        AutoFishController.toggle(client);
    }

    public static void toggleAttacking(Minecraft client) {
        if (getActiveMode() == AutomationMode.ATTACKING) {
            stopAll(client);
            return;
        }

        stopAll(client);

        if (!canStart(client)) return;

        AutoAttackController.start();
    }

    public static void stopAll(Minecraft client) {
        if (AutoFishController.isEnabled()) {
            AutoFishController.toggle(client);
        }

        AutoAttackController.stop();
    }

    private static boolean canStart(Minecraft client) {
        return client != null
                && client.player != null
                && client.level != null
                && client.gameMode != null
                && client.player.isAlive()
                && !client.gameMode.isSpectator()
                && client.gui.screen() == null
                && client.gui.overlay() == null;
    }

    public static void tick(Minecraft client) {
        switch (getActiveMode()) {
            case FISHING -> AutoFishController.tick(client);
            case ATTACKING -> AutoAttackController.tick(client);
            case NONE -> {
            }
        }
    }
}
