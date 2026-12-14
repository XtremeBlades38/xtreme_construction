package com.xtrememc.modtabs;

import com.xtrememc.XtremeConstruction;
import com.xtrememc.modblocks.Modblocks;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;

public class Modtabs {


        public static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(XtremeConstruction.MOD_ID, Registries.CREATIVE_MODE_TAB);

        public static final RegistrySupplier<CreativeModeTab> MOD_TAB=TABS.register("building",
                () -> CreativeTabRegistry.create(
                        Component.translatable("itemGroup.xtreme_construction.building"),
                        ()-> new ItemStack(Modblocks.PAVED_BLOCK.get())
                ));

        public static final RegistrySupplier<CreativeModeTab> TILE_TAB=TABS.register("tiles",
                () -> CreativeTabRegistry.create(
                        Component.translatable("itemGroup.xtreme_construction.tiles"),
                        ()-> new ItemStack(Modblocks.DYED_TILES.get(DyeColor.WHITE).get())
                ));
        public static void register() {
                TABS.register();

        }

}
