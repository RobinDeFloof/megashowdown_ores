package com.robinfloof.megashowdownores.block;

import com.robinfloof.megashowdownores.CobblemonMSDAddonMegaOre;
import com.robinfloof.megashowdownores.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ModCheck;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CobblemonMSDAddonMegaOre.MODID);

    public static final DeferredBlock<Block> megaore = registerBlock("mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                     .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> dyniteore = registerBlock("dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> ziumore = registerBlock("zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> deepslatemegaore = registerBlock("deepslate_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                     .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> deepslatedyniteore = registerBlock("deepslate_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> deepslateziumore = registerBlock("deepslate_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> meteoroidmegaore = registerBlock("meteoroid_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_PINK)));


    public static final DeferredBlock<Block> holystonemegaore = registerBlock("holystone_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> holystonedyniteore = registerBlock("holystone_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> holystoneziumore = registerBlock("holystone_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> depthrockmegaore = registerBlock("depthrock_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> depthrockdyniteore = registerBlock("depthrock_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> depthrockziumore = registerBlock("depthrock_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> dreadrockmegaore = registerBlock("dreadrock_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> dreadrockdyniteore = registerBlock("dreadrock_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> dreadrockziumore = registerBlock("dreadrock_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> shiverstonemegaore = registerBlock("shiverstone_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> shiverstonedyniteore = registerBlock("shiverstone_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> shiverstoneziumore = registerBlock("shiverstone_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> sculkstonemegaore = registerBlock("sculk_stone_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> sculkstonedyniteore = registerBlock("sculk_stone_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> sculkstoneziumore = registerBlock("sculk_stone_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> gloomslatemegaore = registerBlock("gloomslate_mega_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> gloomslatedyniteore = registerBlock("gloomslate_dynite_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> gloomslateziumore = registerBlock("gloomslate_zium_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> fossilore = registerBlock("fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.GRASS).mapColor(MapColor.DIRT)));

    public static final DeferredBlock<Block> sandyfossilore = registerBlock("sandy_fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.SAND).mapColor(MapColor.SAND)));

    public static final DeferredBlock<Block> redfossilore = registerBlock("red_sandy_fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.SAND).mapColor(MapColor.COLOR_RED)));

    public static final DeferredBlock<Block> soulfossilore = registerBlock("soul_sandy_fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.SOUL_SAND).mapColor(MapColor.COLOR_BROWN)));

    public static final DeferredBlock<Block> aetherfossilore = registerBlock("aether_fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.GRASS).mapColor(MapColor.COLOR_LIGHT_BLUE)));

    public static final DeferredBlock<Block> deepsoilfossilore = registerBlock("deepsoil_fossil_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(2f).requiresCorrectToolForDrops().sound(SoundType.GRASS).mapColor(MapColor.COLOR_GRAY)));


    public static final DeferredBlock<Block> megashardblock = registerBlock("mega_shard_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> dyniteblock = registerBlock("dynite_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> ziumfragmentblock = registerBlock("zium_fragment_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.SAND)));


    public static final DeferredBlock<Block> normalterablock = registerBlock("normal_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_LIGHT_GRAY)));

    public static final DeferredBlock<Block> fireterablock = registerBlock("fire_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_ORANGE)));

    public static final DeferredBlock<Block> waterterablock = registerBlock("water_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.WATER)));

    public static final DeferredBlock<Block> grassterablock = registerBlock("grass_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.GRASS)));

    public static final DeferredBlock<Block> electricterablock = registerBlock("electric_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_YELLOW)));

    public static final DeferredBlock<Block> iceterablock = registerBlock("ice_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_LIGHT_BLUE)));

    public static final DeferredBlock<Block> fightingterablock = registerBlock("fighting_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_RED)));

    public static final DeferredBlock<Block> poisonterablock = registerBlock("poison_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_PURPLE)));

    public static final DeferredBlock<Block> groundterablock = registerBlock("ground_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.SAND)));

    public static final DeferredBlock<Block> flyingterablock = registerBlock("flying_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_LIGHT_BLUE)));

    public static final DeferredBlock<Block> psychicterablock = registerBlock("psychic_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_MAGENTA)));

    public static final DeferredBlock<Block> bugterablock = registerBlock("bug_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_LIGHT_GREEN)));

    public static final DeferredBlock<Block> rockterablock = registerBlock("rock_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.DIRT)));

    public static final DeferredBlock<Block> ghostterablock = registerBlock("ghost_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_PURPLE)));

    public static final DeferredBlock<Block> dragonterablock = registerBlock("dragon_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_BLUE)));

    public static final DeferredBlock<Block> darkterablock = registerBlock("dark_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_BLACK)));

    public static final DeferredBlock<Block> steelterablock = registerBlock("steel_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.RAW_IRON)));

    public static final DeferredBlock<Block> fairyterablock = registerBlock("fairy_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.COLOR_PINK)));

    public static final DeferredBlock<Block> stellarterablock = registerBlock("stellar_tera_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL).mapColor(MapColor.TERRACOTTA_WHITE)));


    public static final DeferredBlock<Block> maxmeteorore = registerBlock("max_meteor_ore",
            () -> new DropExperienceBlock(UniformInt.of(2, 5),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> deepslatemaxmeteorore = registerBlock("deepslate_max_meteor_ore",
            () -> new DropExperienceBlock(UniformInt.of(3, 7),
                    BlockBehaviour.Properties.of()
                            .strength(4f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> meteorshardblock = registerBlock("meteor_shard_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
