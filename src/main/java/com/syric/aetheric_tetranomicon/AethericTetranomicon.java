package com.syric.aetheric_tetranomicon;

import com.mojang.logging.LogUtils;
import com.syric.aetheric_tetranomicon.effects.*;
import com.syric.aetheric_tetranomicon.registry.ATItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(AethericTetranomicon.MODID)
public class AethericTetranomicon {
    public static final String MODID = "aetheric_tetranomicon";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AethericTetranomicon(FMLJavaModLoadingContext context) {
        ATItems.ITEMS.register(context.getModEventBus());
    }

}