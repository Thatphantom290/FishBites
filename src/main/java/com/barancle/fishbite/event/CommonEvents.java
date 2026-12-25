package com.barancle.fishbite.event;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.entity.base.BucketableWaterAnimal;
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
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent e) {
        e.register(FBEntities.FLUKE_SHRIMP.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BucketableWaterAnimal.createSeaLevelRangeRule(-3, 0), RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
