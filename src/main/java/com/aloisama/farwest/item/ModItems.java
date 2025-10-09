package com.aloisama.farwest.item;

import com.aloisama.farwest.FarWestMod;
import com.aloisama.farwest.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FarWestMod.MOD_ID);

    public static final DeferredItem<LeadItem> LEAD_INGOT =
            ITEMS.registerItem("lead_ingot", LeadItem::new);

    public static final DeferredItem<Item> LEAD_RAW = ITEMS.registerItem("lead_raw", Item::new);

    public static final DeferredItem<BlockItem> LEAD_ORE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(
            "lead_ore",
            ModBlocks.LEAD_ORE,
            new Item.Properties()
    );

    public static final DeferredItem<BlockItem> DEEPSLATE_LEAD_ORE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(
            "deepslate_lead_ore",
            ModBlocks.DEEPSLATE_LEAD_ORE,
            new Item.Properties()
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
