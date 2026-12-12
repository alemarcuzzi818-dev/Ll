package com.better.superman.server;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class SupermanHandler {
    private static final String ACTIVE = "supermanmod_active";
    private SupermanHandler() {}
    public static void activate(ServerPlayer player, int id) {
        if (id == 0) {
            boolean enabled = !player.getPersistentData().getBoolean(ACTIVE);
            player.getPersistentData().putBoolean(ACTIVE, enabled);
            if (!enabled) {
                player.removeEffect(MobEffects.MOVEMENT_SPEED);
                player.removeEffect(MobEffects.DAMAGE_BOOST);
                player.removeEffect(MobEffects.DAMAGE_RESISTANCE);
                player.removeEffect(MobEffects.JUMP);
                player.removeEffect(MobEffects.SLOW_FALLING);
            }
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(enabled ? "§bSuperman activado" : "§7Superman desactivado"), true);
            return;
        }
        if (!player.getPersistentData().getBoolean(ACTIVE)) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal("§cPrimero pulsa G para transformarte."), true);
            return;
        }
        switch (id) {
            case 1 -> player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
            case 2 -> {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, 160, 3));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 160, 0));
            }
            case 3 -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 2));
            case 4 -> player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 1));
            case 5 -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1));
            case 6 -> player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 4));
            default -> { return; }
        }
    }
}
