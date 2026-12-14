package com.xtrememc.modblocks;

import com.xtrememc.XtremeConstruction;
import com.xtrememc.modtabs.Modtabs;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public class Modblocks {

    public static final DeferredRegister<Block> BLOCKS=
            DeferredRegister.create(XtremeConstruction.MOD_ID, Registries.BLOCK);
    public static final DeferredRegister<Item> BLOCK_ITEMS =
            DeferredRegister.create(XtremeConstruction.MOD_ID,Registries.ITEM);

    public static final Map<DyeColor, RegistrySupplier<Block>> DYED_TILES = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            DYED_TILES.put(color, registerBlock(color.getName() + "_tiles",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(color)
                            .strength(1.0f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)),
                    Modtabs.TILE_TAB));
        }
    }

    private static RegistrySupplier<Block> registerBlock(String name, Supplier<Block> block,
                                                         RegistrySupplier<CreativeModeTab> tab) {
        RegistrySupplier<Block> toReturn = BLOCKS.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(),
                new Item.Properties().arch$tab(tab)));
        return toReturn;
    }

    public static final RegistrySupplier<Block> PAVED_BLOCK=registerBlock("paved_block_1",
            () -> new FacingBlock(BlockBehaviour.Properties.of()
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)),
    Modtabs.MOD_TAB);

    public static final RegistrySupplier<Block> DUST_BLOCK=registerBlock("dusty_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.GRAVEL)),
    Modtabs.MOD_TAB);

    public static RegistrySupplier<Block> whiteTiles() {
        return DYED_TILES.get(DyeColor.WHITE);
    }





    private static RegistrySupplier<Block> registerBlock(String name, Supplier<Block> block) {
        RegistrySupplier<Block> toReturn = BLOCKS.register(name, block);
        BLOCK_ITEMS.register(name, () -> new BlockItem(toReturn.get(),
                new Item.Properties().arch$tab(Modtabs.MOD_TAB)));
        return toReturn;
    }





    public static void register(){
        BLOCKS.register();
        BLOCK_ITEMS.register();
    }
}
