package com.barancle.fishbite.event;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.entity.mob.FlukeShrimp;
import com.barancle.fishbite.registry.FBEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FishBite.MOD_ID)
public class CommonEvents {
    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(FBEntities.FLUKE_SHRIMP.get(), FlukeShrimp.createAttributes().build());
    }
}
