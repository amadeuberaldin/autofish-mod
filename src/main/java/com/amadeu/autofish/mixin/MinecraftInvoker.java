package com.amadeu.autofish.mixin;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface MinecraftInvoker {

    @Invoker("startAttack")
    boolean autofish$invokeStartAttack();

    @Accessor("missTime")
    int autofish$getMissTime();

    @Accessor("missTime")
    void autofish$setMissTime(int missTime);
}
