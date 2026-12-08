package com.example.physicsmod;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(PhysicsMod.MODID)
public class PhysicsMod {
    public static final String MODID = "physicsmod";

    public PhysicsMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(modBus);
        MinecraftForge.EVENT_BUS.register(new BlockBreakHandler());
    }
}
