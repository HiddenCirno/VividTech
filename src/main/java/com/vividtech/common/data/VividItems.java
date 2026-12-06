package com.vividtech.common.data;

import com.vividtech.VividTech;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class VividItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, VividTech.MOD_ID);

    /** 板状形态力场：熵变操控的板形状催化剂。 */
    public static final RegistryObject<Item> PLATE_FIELD_SHAPE = ITEMS.register(
            "plate_field_shape",
            () -> new Item(new Item.Properties().stacksTo(1)));

    private VividItems() {}
}
