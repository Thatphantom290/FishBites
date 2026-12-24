package com.barancle.fishbite;

import com.barancle.fishbite.registry.FBCreativeTabs;
import com.barancle.fishbite.registry.FBEntities;
import com.barancle.fishbite.registry.FBItems;
import com.barancle.fishbite.registry.FBSoundEvents;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

import java.util.Locale;

@Mod(FishBite.MOD_ID)
public class FishBite {
    public static final String MOD_ID = "fishbite";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path.toLowerCase(Locale.ROOT));
    }

    public FishBite(IEventBus modEventBus, ModContainer modContainer) {
        FBItems.ITEMS.register(modEventBus);
        FBEntities.ENTITIES.register(modEventBus);
        FBSoundEvents.SOUND_EVENT.register(modEventBus);
        FBCreativeTabs.CREATIVE_MODE_TAB.register(modEventBus);
    }
}
