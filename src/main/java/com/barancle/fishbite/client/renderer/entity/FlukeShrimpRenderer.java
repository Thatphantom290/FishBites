package com.barancle.fishbite.client.renderer.entity;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.client.model.entity.FlukeShrimpModel;
import com.barancle.fishbite.entity.mob.FlukeShrimp;
import com.barancle.fishbite.registry.FBModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FlukeShrimpRenderer  extends MobRenderer<FlukeShrimp, FlukeShrimpModel> {

    private static final ResourceLocation TEXTURE_LOCATION = FishBite.location("textures/entity/fluke_shrimp/fluke_shrimp.png");

    public FlukeShrimpRenderer(EntityRendererProvider.Context context) {
        super(context, new FlukeShrimpModel(context.bakeLayer(FBModelLayers.FLUKE_SHRIMP)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(FlukeShrimp bewilder) {
        return TEXTURE_LOCATION;
    }
}