package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.entity.mob.CoastalPhas;
import com.barancle.fishbite.entity.mob.FlukeShrimp;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FBEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FishBite.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<FlukeShrimp>> FLUKE_SHRIMP = ENTITIES.register("fluke_shrimp", () -> EntityType.Builder.of(FlukeShrimp::new, MobCategory.WATER_CREATURE).sized(0.6f, 0.4f).build("fluke_shrimp"));
    public static final DeferredHolder<EntityType<?>, EntityType<CoastalPhas>> COASTAL_PHAS = ENTITIES.register("coastal_phas", () -> EntityType.Builder.of(CoastalPhas::new, MobCategory.CREATURE).sized(0.6f, 0.8f).build("coastal_phas"));

}
