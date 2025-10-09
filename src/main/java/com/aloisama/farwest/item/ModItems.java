package com.aloisama.farwest.item;

import com.aloisama.farwest.FarWestMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FarWestMod.MOD_ID);

    public static final DeferredItem<LeadItem> LEAD_INGOT =
            ITEMS.registerItem("lead_ingot", LeadItem::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
