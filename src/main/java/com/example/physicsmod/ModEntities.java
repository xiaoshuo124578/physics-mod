package com.example.physicsmod;

import com.example.physicsmod.entity.DebrisEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, PhysicsMod.MODID);

    public static final RegistryObject<EntityType<DebrisEntity>> DEBRIS =
            ENTITY_TYPES.register("debris", () -> EntityType.Builder
                    .<DebrisEntity>of(DebrisEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(8)
                    .build("debris"));
}
