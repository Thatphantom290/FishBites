package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class FBModelLayers {
    public static final ModelLayerLocation FLUKE_SHRIMP = register("fluke_shrimp");

    private static ModelLayerLocation register(String id) {
        return new ModelLayerLocation(FishBite.location(id), "main");
    }
}
