package com.robinfloof.megashowdownores;

import com.robinfloof.megashowdownores.block.ModBlocks;
import com.robinfloof.megashowdownores.item.ModItems;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CobblemonMSDAddonMegaOre.MODID)
public class CobblemonMSDAddonMegaOre {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "megashowdownores";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "megashowdownores" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "megashowdownores" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "megashowdownores" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a creative tab with the id "megashowdownores:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MSDORES_ITEMS = CREATIVE_MODE_TABS.register("msdores_items", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.msdores_items")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.megashard.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.megashard.get());
                output.accept(ModItems.dynite.get());
                output.accept(ModItems.ziumframent.get());
                output.accept(ModItems.fossilfragment.get());

                output.accept(ModItems.megadust.get());
                output.accept(ModItems.dynitedust.get());
                output.accept(ModItems.ziumdust.get());

                output.accept(ModBlocks.megashardblock.get());
                output.accept(ModBlocks.dyniteblock.get());
                output.accept(ModBlocks.ziumfragmentblock.get());

                output.accept(ModBlocks.normalterablock.get());
                output.accept(ModBlocks.fireterablock.get());
                output.accept(ModBlocks.waterterablock.get());
                output.accept(ModBlocks.grassterablock.get());
                output.accept(ModBlocks.electricterablock.get());
                output.accept(ModBlocks.iceterablock.get());
                output.accept(ModBlocks.fightingterablock.get());
                output.accept(ModBlocks.poisonterablock.get());
                output.accept(ModBlocks.groundterablock.get());
                output.accept(ModBlocks.flyingterablock.get());
                output.accept(ModBlocks.psychicterablock.get());
                output.accept(ModBlocks.bugterablock.get());
                output.accept(ModBlocks.rockterablock.get());
                output.accept(ModBlocks.ghostterablock.get());
                output.accept(ModBlocks.dragonterablock.get());
                output.accept(ModBlocks.darkterablock.get());
                output.accept(ModBlocks.steelterablock.get());
                output.accept(ModBlocks.fairyterablock.get());
                output.accept(ModBlocks.stellarterablock.get());
            }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MSDORES_ORES = CREATIVE_MODE_TABS.register("msdores_ores", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.msdores_ores")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModBlocks.megaore.get().asItem().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.megaore.get());
                output.accept(ModBlocks.dyniteore.get());
                output.accept(ModBlocks.ziumore.get());

                output.accept(ModBlocks.deepslatemegaore.get());
                output.accept(ModBlocks.deepslatedyniteore.get());
                output.accept(ModBlocks.deepslateziumore.get());

                output.accept(ModBlocks.meteoroidmegaore.get());

                output.accept(ModBlocks.holystonemegaore.get());
                output.accept(ModBlocks.holystonedyniteore.get());
                output.accept(ModBlocks.holystoneziumore.get());

                output.accept(ModBlocks.depthrockmegaore.get());
                output.accept(ModBlocks.depthrockdyniteore.get());
                output.accept(ModBlocks.depthrockziumore.get());

                output.accept(ModBlocks.dreadrockmegaore.get());
                output.accept(ModBlocks.dreadrockdyniteore.get());
                output.accept(ModBlocks.dreadrockziumore.get());

                output.accept(ModBlocks.shiverstonemegaore.get());
                output.accept(ModBlocks.shiverstonedyniteore.get());
                output.accept(ModBlocks.shiverstoneziumore.get());

                output.accept(ModBlocks.gloomslatemegaore.get());
                output.accept(ModBlocks.gloomslatedyniteore.get());
                output.accept(ModBlocks.gloomslateziumore.get());

                output.accept(ModBlocks.sculkstonemegaore.get());
                output.accept(ModBlocks.sculkstonedyniteore.get());
                output.accept(ModBlocks.sculkstoneziumore.get());

                output.accept(ModBlocks.fossilore.get());
                output.accept(ModBlocks.sandyfossilore.get());
                output.accept(ModBlocks.redfossilore.get());
                output.accept(ModBlocks.soulfossilore.get());
                output.accept(ModBlocks.aetherfossilore.get());
                output.accept(ModBlocks.deepsoilfossilore.get());
            }).build());


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CobblemonMSDAddonMegaOre(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (CobblemonMSDAddonMegaOre) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
