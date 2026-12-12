package com.better.superman.network;

import com.better.superman.server.SupermanHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import java.util.function.Supplier;

public class PowerPacket {
    private final int powerId;
    public PowerPacket(int powerId) { this.powerId = powerId; }
    public static void encode(PowerPacket packet, FriendlyByteBuf buffer) { buffer.writeVarInt(packet.powerId); }
    public static PowerPacket decode(FriendlyByteBuf buffer) { return new PowerPacket(buffer.readVarInt()); }
    public static void handle(PowerPacket packet, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            if (context.getSender() != null) SupermanHandler.activate(context.getSender(), packet.powerId);
        });
        context.setPacketHandled(true);
    }
}
