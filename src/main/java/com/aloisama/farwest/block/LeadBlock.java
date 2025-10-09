package com.aloisama.farwest.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;

public class LeadBlock extends Block {
    public LeadBlock(Properties properties) {
        super(properties);
    }

    public static final DeferredBlock<Block> LEAD_ORE = ModBlocks.BLOCKS.register(
            "lead_ore",
            (registryName) -> new DropExperienceBlock(
                    UniformInt.of(2, 4),
                    BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, registryName))
                            .destroyTime(2.0f)
                            .explosionResistance(10.0f)
                            .sound(SoundType.STONE)
                            .lightLevel(state -> 7)
                            .requiresCorrectToolForDrops()

            ));

    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = ModBlocks.BLOCKS.register(
            "deepslate_lead_ore",
            (registryName) -> new DropExperienceBlock(
                    UniformInt.of(4, 8),
                    BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK, registryName))
                            .destroyTime(3)
                            .explosionResistance(15f)
                            .sound(SoundType.STONE)
                            .lightLevel(state -> 3)
                            .requiresCorrectToolForDrops()
            ));
}
