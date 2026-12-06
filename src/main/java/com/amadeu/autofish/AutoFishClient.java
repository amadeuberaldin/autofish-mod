package com.amadeu.autofish;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AutoFishClient implements ClientModInitializer {

    private static final KeyMapping.Category AUTO_FISH_CATEGORY =
            KeyMapping.Category.register(
                    Identifier.fromNamespaceAndPath("autofish", "main"));

    private static KeyMapping toggleFishingKey;
    private static KeyMapping toggleAttackingKey;
    private static KeyMapping toggleHudKey;
    private static KeyMapping toggleMessagesKey;
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        AutoFishConfig.load();

        openMenuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.open_menu",
                InputConstants.KEY_O,
                AUTO_FISH_CATEGORY));

        toggleFishingKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.toggle",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_NUMPAD7,
                AUTO_FISH_CATEGORY));

        toggleAttackingKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.toggle_attack",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_NUMPAD8,
                AUTO_FISH_CATEGORY));

        toggleHudKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.toggle_hud",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_H,
                AUTO_FISH_CATEGORY));

        toggleMessagesKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.autofish.toggle_messages",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_M,
                AUTO_FISH_CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (toggleFishingKey.consumeClick()) {
                AutomationManager.toggleFishing(client);
            }

            while (toggleAttackingKey.consumeClick()) {
                AutomationManager.toggleAttacking(client);
            }

            while (openMenuKey.consumeClick()) {
                if (client.player != null) {
                    client.setScreenAndShow(new AutoFishConfigScreen(null));
                }
            }

            while (toggleHudKey.consumeClick()) {
                AutoFishConfig.get().showHud =
                        !AutoFishConfig.get().showHud;

                AutoFishConfig.save();

                if (client.player != null) {
                    client.player.sendSystemMessage(
                            Component.literal("AutoFish HUD: "
                                    + (AutoFishConfig.get().showHud
                                    ? "ON" : "OFF")));
                }
            }

            while (toggleMessagesKey.consumeClick()) {
                AutoFishConfig.get().showActionbarMessages =
                        !AutoFishConfig.get().showActionbarMessages;

                AutoFishConfig.save();

                if (client.player != null) {
                    client.player.sendSystemMessage(
                            Component.literal("AutoFish mensagens: "
                                    + (AutoFishConfig.get().showActionbarMessages
                                    ? "ON" : "OFF")));
                }
            }

            AutomationManager.tick(client);
        });

        HudRenderer.register();
    }
}
