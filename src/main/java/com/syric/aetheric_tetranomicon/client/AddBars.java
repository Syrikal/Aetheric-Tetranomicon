package com.syric.aetheric_tetranomicon.client;

import com.syric.aetheric_tetranomicon.AethericTetranomicon;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import se.mickelus.tetra.blocks.workbench.gui.WorkbenchStatsGui;
import se.mickelus.tetra.effect.ItemEffect;
import se.mickelus.tetra.gui.stats.bar.GuiStatBar;
import se.mickelus.tetra.gui.stats.getter.LabelGetterBasic;
import se.mickelus.tetra.gui.stats.getter.StatGetterEffectLevel;
import se.mickelus.tetra.gui.stats.getter.TooltipGetterNone;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HoloStatsGui;

import java.util.ArrayList;
import java.util.List;

import static com.syric.aetheric_tetranomicon.registry.ATTetraItemEffects.*;

@Mod.EventBusSubscriber(
        modid = AethericTetranomicon.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class AddBars {

    @SubscribeEvent
    public static void addAllEffectBars(FMLClientSetupEvent event) {
        List<GuiStatBar> statBars = new ArrayList<>();

        addStatBar(statBars, aetheric, "aetheric");
        addStatBar(statBars, ambrosia_seeker_tool, "ambrosia_tool");
        addStatBar(statBars, ambrosia_seeker_weapon, "ambrosia_weapon");
        addStatBar(statBars, brittle_tool, "brittle_tool");
        addStatBar(statBars, brittle_weapon, "brittle_weapon");
        addStatBar(statBars, harvester, "harvester");
        addStatBar(statBars, levitator_tool, "levitator_tool");
        addStatBar(statBars, levitator_weapon, "levitator_weapon");
        addStatBar(statBars, tenacity_tool, "tenacity_tool");
        addStatBar(statBars, tenacity_weapon, "tenacity_weapon");
        addStatBar(statBars, phoenix, "phoenix");
        addStatBar(statBars, valkyrie, "valkyrie");
        addStatBar(statBars, veridium_infusable, "veridium_infusable");

        statBars.forEach(WorkbenchStatsGui::addBar);
        statBars.forEach(HoloStatsGui::addBar);
        
    }

    private static void addStatBar(List<GuiStatBar> list, ItemEffect effect, String name) {
        list.add(new GuiStatBar(0, 0, 59,
                ("tetra.stats." + name),
                0.0, 1.0, false,
                new StatGetterEffectLevel(effect, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats." + name + ".tooltip")));
    }
    
}
