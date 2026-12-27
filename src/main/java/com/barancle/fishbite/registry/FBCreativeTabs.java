package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FBCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FishBite.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FISH_BITE_TAB = CREATIVE_MODE_TAB.register("fish_bite_creative_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FBItems.RAW_FLUKE_SHRIMP.get()))
                    .title(Component.translatable("creative_tab.fish_bite"))
                    .displayItems((parameters, output) -> {

                        output.accept(FBItems.FLUKE_SHRIMP_SPAWN_EGG);

                        output.accept(FBItems.RAW_FLUKE_SHRIMP);

                        output.accept(FBItems.FLUKE_SHRIMP_BUCKET);

                        output.accept(FBItems.COASTAL_PHAS_SPAWN_EGG);
                    })
                    .build());
}