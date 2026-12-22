package com.syric.aetheric_tetranomicon.client;

import com.syric.aetheric_tetranomicon.AethericTetranomicon;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import se.mickelus.tetra.blocks.workbench.gui.WorkbenchStatsGui;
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
        
        statBars.add(new GuiStatBar(0, 0, 59, 
                "tetra.stats.aetheric",
                0.0, 1.0, false,
                new StatGetterEffectLevel(aetheric, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.aetheric.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.ambrosia_tool",
                0.0, 1.0, false,
                new StatGetterEffectLevel(ambrosia_seeker_tool, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.ambrosia_tool.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.ambrosia_weapon",
                0.0, 1.0, false,
                new StatGetterEffectLevel(ambrosia_seeker_weapon, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.ambrosia_weapon.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.brittle_tool",
                0.0, 1.0, false,
                new StatGetterEffectLevel(brittle_tool, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.brittle_tool.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.brittle_weapon",
                0.0, 1.0, false,
                new StatGetterEffectLevel(brittle_weapon, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.brittle_weapon.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.harvester",
                0.0, 1.0, false,
                new StatGetterEffectLevel(harvester, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.harvester.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.levitator_tool",
                0.0, 1.0, false,
                new StatGetterEffectLevel(levitator_tool, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.levitator_tool.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.levitator_weapon",
                0.0, 1.0, false,
                new StatGetterEffectLevel(levitator_weapon, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.levitator_weapon.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.tenacity_tool",
                0.0, 1.0, false,
                new StatGetterEffectLevel(tenacity_tool, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.tenacity_tool.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.tenacity_weapon",
                0.0, 1.0, false,
                new StatGetterEffectLevel(tenacity_weapon, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.tenacity_weapon.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.phoenix",
                0.0, 1.0, false,
                new StatGetterEffectLevel(phoenix, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.phoenix.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.valkyrie",
                0.0, 1.0, false,
                new StatGetterEffectLevel(valkyrie, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.valkyrie.tooltip")));

        statBars.add(new GuiStatBar(0, 0, 59,
                "tetra.stats.veridium_infusable",
                0.0, 1.0, false,
                new StatGetterEffectLevel(veridium_infusable, 1.0),
                LabelGetterBasic.noLabel,
                new TooltipGetterNone("tetra.stats.veridium_infusable.tooltip")));

        statBars.forEach(WorkbenchStatsGui::addBar);
        statBars.forEach(HoloStatsGui::addBar);
        
    }
    
}
