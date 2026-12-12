package com.better.superman.client;

import com.better.superman.network.ModNetwork;
import com.better.superman.network.PowerPacket;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "supermanmod", value = Dist.CLIENT)
public class ClientEvents {
    private static void send(int id, String name) {
        ModNetwork.CHANNEL.sendToServer(new PowerPacket(id));
        ClientState.lastPowerMillis = System.currentTimeMillis();
        ClientState.lastPowerName = name;
    }
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;
        while (ModKeybinds.TRANSFORM.consumeClick()) {
            ClientState.active = !ClientState.active;
            send(0, "Transformación");
        }
        while (ModKeybinds.LASER.consumeClick()) send(1, "Visión láser");
        while (ModKeybinds.JUMP.consumeClick()) send(2, "Super salto");
        while (ModKeybinds.SPEED.consumeClick()) send(3, "Super velocidad");
        while (ModKeybinds.STRENGTH.consumeClick()) send(4, "Super fuerza");
        while (ModKeybinds.BREATH.consumeClick()) send(5, "Aliento helado");
        while (ModKeybinds.INVULN.consumeClick()) send(6, "Invulnerabilidad");
    }
}
