package com.syric.aetheric_tetranomicon.util;

import com.syric.aetheric_tetranomicon.AethericTetranomicon;
import com.syric.aetheric_tetranomicon.effects.*;
import com.syric.aetheric_tetranomicon.registry.ATTetraItemEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import se.mickelus.tetra.event.ModularLooseProjectilesEvent;
import se.mickelus.tetra.items.modular.ModularItem;
import se.mickelus.tetra.items.modular.impl.bow.ModularBowItem;
import se.mickelus.tetra.items.modular.impl.crossbow.AbstractModularCrossbowItem;

@Mod.EventBusSubscriber(modid = AethericTetranomicon.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ArrowUtil {

    public static void addTags(ItemStack bowStack, AbstractArrow arrow, Player player, int drawProgress) {

        if (bowStack.getItem() instanceof ModularItem modularItem) {
            if (modularItem instanceof ModularBowItem || modularItem instanceof AbstractModularCrossbowItem) {
                boolean aetheric = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.aetheric) > 0;
                boolean ambrosia_seeker = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.ambrosia_seeker_weapon) > 0;
                boolean levitator = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.levitator_weapon) > 0;
                boolean tenacity = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.tenacity_weapon) > 0;
                boolean phoenix = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.phoenix) > 0;


                if (aetheric) {
                    arrow.addTag("aetheric");
                }
                if (ambrosia_seeker) {
                    arrow.addTag("ambrosia_seeker");
                    arrow.addTag("drawProgress_" + drawProgress);
                }
                if (levitator) {
                    arrow.addTag("levitator");
                    arrow.addTag("drawProgress_" + drawProgress);
                }
                if (tenacity) {
                    arrow.addTag("tenacity");
                    arrow.addTag("stackDamage_" + bowStack.getDamageValue());
                    arrow.addTag("maxDamage_" + bowStack.getMaxDamage());
                }
                if (phoenix) {
                    arrow.addTag("phoenix");
                    int time = EnchantmentHelper.getEnchantmentLevel(Enchantments.FLAMING_ARROWS, player) > 0 ? 40 : 20;
                    arrow.addTag("phoenixTime_" + time);
                }
            }
        }
    }

    public static AbstractArrow replaceArrow(ItemStack bowStack, AbstractArrow arrow, Player player, int drawProgress) {

        if (bowStack.getItem() instanceof ModularItem modularItem) {
            if (modularItem instanceof ModularBowItem || modularItem instanceof AbstractModularCrossbowItem) {
                boolean aetheric = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.aetheric) > 0;
                boolean ambrosia_seeker = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.ambrosia_seeker_weapon) > 0;
                boolean levitator = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.levitator_weapon) > 0;
                boolean tenacity = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.tenacity_weapon) > 0;
                boolean phoenix = modularItem.getEffectLevel(bowStack, ATTetraItemEffects.phoenix) > 0;


                if (aetheric) {
                    arrow.addTag("aetheric");
                }
                if (ambrosia_seeker) {
                    arrow.addTag("ambrosia_seeker");
                    arrow.addTag("drawProgress_" + drawProgress);
                }
                if (levitator) {
                    arrow.addTag("levitator");
                    arrow.addTag("drawProgress_" + drawProgress);
                }
                if (tenacity) {
                    arrow.addTag("tenacity");
                    arrow.addTag("stackDamage_" + bowStack.getDamageValue());
                    arrow.addTag("maxDamage_" + bowStack.getMaxDamage());
                }
                if (phoenix) {
                    arrow.addTag("phoenix");
                    int time = EnchantmentHelper.getEnchantmentLevel(Enchantments.FLAMING_ARROWS, player) > 0 ? 40 : 20;
                    arrow.addTag("phoenixTime_" + time);
                }
            }
        }

        return arrow;
    }

    @SubscribeEvent
    public static void arrowEvent(ModularLooseProjectilesEvent event) {

        ItemStack bowStack = event.getFiringStack();
        Player player = event.getShooter();
        int drawProgress = event.getDrawProgress();

        event.addProjectileRemapper(abstractArrow -> {addTags(bowStack, abstractArrow, player, drawProgress); return abstractArrow;});
    }

}
