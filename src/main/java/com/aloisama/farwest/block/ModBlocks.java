package com.aloisama.farwest.block;

import com.aloisama.farwest.FarWestMod;

import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(FarWestMod.MOD_ID);

    public static final DeferredBlock<Block> LEAD_ORE = LeadBlock.LEAD_ORE;
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = LeadBlock.DEEPSLATE_LEAD_ORE;

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
