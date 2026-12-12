package com.better.superman.client;

import com.better.superman.SupermanMod;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = SupermanMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = net.minecraftforge.api.distmarker.Dist.CLIENT)
public class ModKeybinds {
    public static final String CATEGORY = "key.categories.supermanmod";
    public static final KeyMapping TRANSFORM = key("transform", GLFW.GLFW_KEY_G);
    public static final KeyMapping LASER = key("laser", GLFW.GLFW_KEY_Z);
    public static final KeyMapping JUMP = key("jump", GLFW.GLFW_KEY_X);
    public static final KeyMapping SPEED = key("speed", GLFW.GLFW_KEY_C);
    public static final KeyMapping STRENGTH = key("strength", GLFW.GLFW_KEY_V);
    public static final KeyMapping BREATH = key("breath", GLFW.GLFW_KEY_B);
    public static final KeyMapping INVULN = key("invuln", GLFW.GLFW_KEY_H);
    private static KeyMapping key(String name, int code) {
        return new KeyMapping("key.supermanmod." + name, code, CATEGORY);
    }
    @SubscribeEvent public static void register(RegisterKeyMappingsEvent event) {
        event.register(TRANSFORM); event.register(LASER); event.register(JUMP); event.register(SPEED);
        event.register(STRENGTH); event.register(BREATH); event.register(INVULN);
    }
}
