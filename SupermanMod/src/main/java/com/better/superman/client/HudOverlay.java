package com.better.superman.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "supermanmod", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class HudOverlay implements IGuiOverlay {
    private static final HudOverlay INSTANCE = new HudOverlay();
    @SubscribeEvent
    public static void register(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("superman_hud", INSTANCE);
    }
    @Override
    public void render(ForgeGui gui, GuiGraphics gfx, float partialTick, int screenWidth, int screenHeight) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui || mc.player.isSpectator()) return;
        int x = 6, y = 6, line = 10;
        gfx.drawString(mc.font, ClientState.active ? "§bSUPERMAN §a[ON]" : "§7Superman §c[OFF]", x, y, 0xFFFFFF, true);
        if (ClientState.active) {
            gfx.drawString(mc.font, "§7Z §fLáser   §7X §fSalto   §7C §fVelocidad", x, y + line, 0xFFFFFF, true);
            gfx.drawString(mc.font, "§7V §fFuerza  §7B §fAliento  §7H §fEscudo", x, y + 20, 0xFFFFFF, true);
            line += 20;
        } else {
            gfx.drawString(mc.font, "§7Pulsa §fG §7para transformarte", x, y + line, 0xFFFFFF, true);
        }
        long delta = System.currentTimeMillis() - ClientState.lastPowerMillis;
        if (delta < 1500 && !ClientState.lastPowerName.isEmpty()) {
            int alpha = (int)(255 * (1.0f - delta / 1500.0f));
            gfx.drawString(mc.font, "§b» " + ClientState.lastPowerName, x, y + line + 6, (alpha << 24) | 0x4D6BFE, true);
        }
    }
}
