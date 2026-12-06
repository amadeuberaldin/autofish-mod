package com.amadeu.autofish;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;

public class InputHelper {

    public static void useFishingRod(Minecraft client, InteractionHand hand) {
        if (client == null || client.player == null || client.gameMode == null) {
            return;
        }

        ItemStack itemStack = client.player.getItemInHand(hand);

        if (itemStack.isEmpty()) {
            return;
        }

        SwingAnimation animation = itemStack.getInteractAnimation();

        InteractionResult result = client.gameMode.useItem(client.player, hand);

        if (result instanceof InteractionResult.Success success) {
            if (success.swingSource() == InteractionResult.SwingSource.PREDICTED) {
                client.player.swing(hand, animation, false);
            }

            client.player.itemUsed(hand);
        }
    }
}
