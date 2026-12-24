package com.barancle.fishbite.registry;

import com.barancle.fishbite.FishBite;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FBSoundEvents {

    public static final DeferredRegister<SoundEvent> SOUND_EVENT = DeferredRegister.create(Registries.SOUND_EVENT, FishBite.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> FLUKE_SHRIMP_IDLE = registerSoundEvent("fluke_shrimp_idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> FLUKE_SHRIMP_HURT = registerSoundEvent("fluke_shrimp_hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> FLUKE_SHRIMP_DEATH = registerSoundEvent("fluke_shrimp_death");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String soundName) {
        return SOUND_EVENT.register(soundName, () -> SoundEvent.createVariableRangeEvent(FishBite.location(soundName)));
    }

    private static DeferredHolder<SoundEvent, SoundEvent> registerFixedRangeSoundEvent(String soundName, float range) {
        return SOUND_EVENT.register(soundName, () -> SoundEvent.createFixedRangeEvent(FishBite.location(soundName), range));
    }


}
