package com.better.superman;

import com.better.superman.network.ModNetwork;
import net.minecraftforge.fml.common.Mod;

@Mod(SupermanMod.MODID)
public class SupermanMod {
    public static final String MODID = "supermanmod";
    public SupermanMod() { ModNetwork.register(); }
}
