package com.syric.aetheric_tetranomicon.compat;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.zepalesque.redux.client.audio.ReduxSoundEvents;
import net.zepalesque.redux.item.ReduxItems;

public class ReduxCompat {

    public static Component getInfusionComponent() {
        return ReduxItems.TooltipUtils.SHIFT_OR_DEFAULT.apply(net.minecraft.network.chat.Component.translatable("gui.aether_redux.infusion_tooltip"));
    }

    public static SoundEvent getInfusionSound() {
        return ReduxSoundEvents.INFUSE_ITEM.get();
    }
}
