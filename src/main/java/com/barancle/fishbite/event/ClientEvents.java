package com.barancle.fishbite.event;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.client.model.entity.CoastalPhasModel;
import com.barancle.fishbite.client.model.entity.FlukeShrimpModel;
import com.barancle.fishbite.client.renderer.entity.CoastalPhasRenderer;
import com.barancle.fishbite.client.renderer.entity.FlukeShrimpRenderer;
import com.barancle.fishbite.registry.FBEntities;
import com.barancle.fishbite.registry.FBModelLayers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FishBite.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FBEntities.FLUKE_SHRIMP.get(), FlukeShrimpRenderer::new);
        event.registerEntityRenderer(FBEntities.COASTAL_PHAS.get(), CoastalPhasRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FBModelLayers.FLUKE_SHRIMP, FlukeShrimpModel::createBodyLayer);
        event.registerLayerDefinition(FBModelLayers.COASTAL_PHAS, CoastalPhasModel::createBodyLayer);
        event.registerLayerDefinition(FBModelLayers.PHASLE, CoastalPhasModel::createBabyLayer);
    }
}