package com.amadeu.autofish;

import com.amadeu.autofish.mixin.MinecraftInvoker;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.phys.EntityHitResult;

public final class AutoAttackController {

    private static boolean enabled = false;
    private static long startTime = 0;

    private AutoAttackController() {
    }

    public static void start() {
        if (enabled) return;

        enabled = true;
        startTime = System.nanoTime();
    }

    public static void stop() {
        enabled = false;
        startTime = 0;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static long getElapsedSeconds() {
        if (!enabled) return 0;

        return (System.nanoTime() - startTime) / 1_000_000_000L;
    }

    public static boolean hasValidWeapon(Minecraft client) {
        if (client.player == null) return false;

        ItemStack stack = client.player.getMainHandItem();

        if (stack.isEmpty()) return false;

        if (stack.has(DataComponents.PIERCING_WEAPON)) {
            return false;
        }

        return stack.typeHolder().is(ItemTags.SWORDS)
                || stack.typeHolder().is(ItemTags.AXES)
                || stack.getItem() instanceof MaceItem;
    }

    public static boolean hasValidTarget(Minecraft client) {
        if (!(client.hitResult instanceof EntityHitResult hit)) {
            return false;
        }

        if (!(hit.getEntity() instanceof Mob mob)) {
            return false;
        }

        if (!mob.isAlive()) return false;

        if (mob instanceof TamableAnimal animal && animal.isTame()) {
            return false;
        }

        return true;
    }

    public static void tick(Minecraft client) {
        if (!enabled) return;

        if (client == null
                || client.player == null
                || client.level == null
                || client.gameMode == null) {
            return;
        }

        if (!hasValidWeapon(client)) return;

        if (!canAttackWithCurrentWeapon(client)) return;

        if (!hasValidTarget(client)) return;

        if (client.player.getAttackStrengthScale(0.0F) < 1.0F) {
            return;
        }

        executeAttack(client);
    }

    private static boolean canAttackWithCurrentWeapon(Minecraft client) {
        ItemStack stack = client.player.getMainHandItem();

        if (!(stack.getItem() instanceof MaceItem)) {
            return true;
        }

        return MaceItem.canSmashAttack(client.player)
                && !client.player.onGround()
                && client.player.getDeltaMovement().y < 0.0;
    }

    private static void executeAttack(Minecraft client) {
        MinecraftInvoker invoker = (MinecraftInvoker) client;

        if (client.gui.screen() == null
                || client.gui.screen().getClass() != ChatScreen.class) {
            invoker.autofish$invokeStartAttack();
            return;
        }

        int originalMissTime = invoker.autofish$getMissTime();

        try {
            invoker.autofish$setMissTime(0);
            invoker.autofish$invokeStartAttack();
        } finally {
            invoker.autofish$setMissTime(originalMissTime);
        }
    }
}
