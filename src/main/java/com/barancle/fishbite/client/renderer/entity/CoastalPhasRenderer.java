package com.barancle.fishbite.client.renderer.entity;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.client.model.entity.CoastalPhasModel;
import com.barancle.fishbite.entity.mob.CoastalPhas;
import com.barancle.fishbite.registry.FBModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CoastalPhasRenderer extends MobRenderer<CoastalPhas, CoastalPhasModel<CoastalPhas>> {

    private static final ResourceLocation PHASLE_TEXTURE = FishBite.location("textures/entity/coastal_phas/phasle.png");
    private static final ResourceLocation COASTAL_PHAS = FishBite.location("textures/entity/coastal_phas/adult_coastal_phas.png");
    private final CoastalPhasModel<CoastalPhas> adultModel = this.getModel();
    private final CoastalPhasModel<CoastalPhas> babyModel;


    public CoastalPhasRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new CoastalPhasModel<>(ctx.bakeLayer(FBModelLayers.COASTAL_PHAS)), 0.35F);
        this.babyModel = new CoastalPhasModel<>(ctx.bakeLayer(FBModelLayers.PHASLE));
    }

    @Override
    public void render(CoastalPhas coastalPhas, float f, float g, PoseStack poseStack, MultiBufferSource multiBufferSource, int i) {
        this.model = coastalPhas.isBaby() ? this.babyModel : this.adultModel;
        super.render(coastalPhas, f, g, poseStack, multiBufferSource, i);
    }

    @Override
    public ResourceLocation getTextureLocation(CoastalPhas coastalPhas) {
        return coastalPhas.isBaby() ? PHASLE_TEXTURE : COASTAL_PHAS;
    }
}
