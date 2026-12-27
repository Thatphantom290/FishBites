package com.barancle.fishbite.event;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.entity.mob.CoastalPhas;
import com.barancle.fishbite.entity.mob.FlukeShrimp;
import com.barancle.fishbite.registry.FBEntities;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = FishBite.MOD_ID)
public class CommonEvents {
    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(FBEntities.FLUKE_SHRIMP.get(), FlukeShrimp.createAttributes().build());
        event.put(FBEntities.COASTAL_PHAS.get(), CoastalPhas.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent e) {
        e.register(FBEntities.FLUKE_SHRIMP.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.WORLD_SURFACE, FlukeShrimp::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        e.register(FBEntities.COASTAL_PHAS.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, CoastalPhas::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
