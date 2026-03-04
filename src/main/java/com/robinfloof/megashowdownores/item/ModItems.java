package com.robinfloof.megashowdownores.item;

import com.robinfloof.megashowdownores.CobblemonMSDAddonMegaOre;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CobblemonMSDAddonMegaOre.MODID);

    public static final DeferredItem<Item> megashard = ITEMS.register("mega_shard",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> megadust = ITEMS.register("mega_dust",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> dynite = ITEMS.register("dynite",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> dynitedust = ITEMS.register("dynite_dust",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ziumframent = ITEMS.register("zium_fragment",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ziumdust = ITEMS.register("zium_dust",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> fossilfragment = ITEMS.register("fossil_fragment",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> maxmeteorshard = ITEMS.register("max_meteor_shard",
            ()-> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
