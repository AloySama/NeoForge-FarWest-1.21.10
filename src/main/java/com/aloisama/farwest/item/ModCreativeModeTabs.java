package com.aloisama.farwest.item;

import com.aloisama.farwest.FarWestMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FarWestMod.MOD_ID);

    public static final Supplier<CreativeModeTab> LEAD_ITEM_TAB = CREATIVE_MODE_TAB.register(
            "lead_item_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.LEAD_INGOT.get()))
                    .title(Component.translatable("creativetab.neoforge_farwest_aloisama.lead_item"))
                    .displayItems((item, output) -> {
                        output.accept(ModItems.LEAD_INGOT);
                        output.accept(ModItems.LEAD_RAW);
                    })
                    .build());

    public static final Supplier<CreativeModeTab> LEAD_BLOCK_TAB = CREATIVE_MODE_TAB.register(
            "lead_block_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.LEAD_ORE_BLOCK_ITEM.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(FarWestMod.MOD_ID, "lead_item_tab"))
                    .title(Component.translatable("creativetab.neoforge_farwest_aloisama.lead_block"))
                    .displayItems((item, output) -> {
                        output.accept(ModItems.LEAD_ORE_BLOCK_ITEM);
                        output.accept(ModItems.DEEPSLATE_LEAD_ORE_BLOCK_ITEM);
                    })
                    .build());



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
