package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import com.barancle.fishbite.item.FBFishBucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FBItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FishBite.MOD_ID);

    public static final DeferredItem<SpawnEggItem> FLUKE_SHRIMP_SPAWN_EGG = ITEMS.register("fluke_shrimp_spawn_egg", () -> new SpawnEggItem(FBEntities.FLUKE_SHRIMP.get(), 0x637f34, 0xc7b254, new Item.Properties()));
        public static final DeferredItem<SpawnEggItem> COASTAL_PHAS_SPAWN_EGG = ITEMS.register("coastal_phas_spawn_egg", () -> new SpawnEggItem(FBEntities.COASTAL_PHAS.get(), 0xb57b39, 0xac2a12, new Item.Properties()));

    public static final DeferredItem<Item> RAW_FLUKE_SHRIMP = ITEMS.register("raw_fluke_shrimp", () -> new Item(new Item.Properties().food(FBFoodProperties.RAW_FLUKE_SHRIMP)));


    public static final DeferredItem<Item> FLUKE_SHRIMP_BUCKET = ITEMS.register("fluke_shrimp_bucket", () -> new FBFishBucketItem(FBEntities.FLUKE_SHRIMP, () -> Fluids.WATER, Items.BUCKET, false, new Item.Properties().stacksTo(1)));
}
