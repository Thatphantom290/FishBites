package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class FBItemTags {
    public static final TagKey<Item> FISHIES = modItemTag("fishies");

    private static TagKey<Item> modItemTag(String name) {
        return itemTag(FishBite.MOD_ID, name);
    }

    public static TagKey<Item> itemTag(String modid, String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(modid, name));
    }
}
