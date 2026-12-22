package com.syric.aetheric_tetranomicon.effects;

import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.item.AetherItems;
import com.syric.aetheric_tetranomicon.AethericTetranomicon;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import se.mickelus.tetra.items.modular.ModularItem;

import static com.syric.aetheric_tetranomicon.registry.ATTetraItemEffects.valkyrie;

@Mod.EventBusSubscriber(modid = AethericTetranomicon.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ValkyrieEffect {

    /**
     * @param event Valkyrian tools drop golden amber from golden oak logs.
     */
    @SubscribeEvent
    public static void breakEvent(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        Level level = player.level();
        BlockPos blockPos = event.getPos();
        ItemStack heldStack = player.getMainHandItem();
        BlockState blockState = event.getState();

        if (heldStack.getItem() instanceof ModularItem item) {
            int effectlevel = item.getEffectLevel(heldStack, valkyrie);

            boolean notCanceled = !event.isCanceled();
            boolean valkyrian = effectlevel > 0;
            boolean goldenOak = blockState.is(AetherBlocks.GOLDEN_OAK_LOG.get()) || blockState.is(AetherBlocks.GOLDEN_OAK_WOOD.get());
            boolean noSilkTouch = !EnchantmentHelper.hasSilkTouch(heldStack);

            if (valkyrian && notCanceled && goldenOak && noSilkTouch) {
                boolean two = level.getRandom().nextBoolean();
                ItemEntity itemEntity = new ItemEntity(level, (double) blockPos.getX() + 0.5, (double) blockPos.getY() + 0.5, (double) blockPos.getZ() + 0.5, new ItemStack(AetherItems.GOLDEN_AMBER.get(), two ? 2 : 1));
                level.addFreshEntity(itemEntity);
            }
        }
    }

}
