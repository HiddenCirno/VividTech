package com.vividtech;

import com.vividtech.common.data.SpaceElevatorMainframeStructure;
import com.vividtech.common.data.VividCovers;
import com.vividtech.common.data.VividItems;
import com.vividtech.common.data.VividMachines;
import com.vividtech.common.data.VividRecipeConditions;
import com.vividtech.common.data.VividRecipeTypes;
import com.vividtech.common.machine.multiblock.electric.AdvancedSlaughterhouseExpectationCache;
import com.vividtech.common.menu.VividMenus;
import com.vividtech.common.network.VividNetwork;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.cover.CoverDefinition;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.condition.RecipeConditionType;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(VividTech.MOD_ID)
public class VividTech {

    public static final String MOD_ID = "vividtech";

    public VividTech() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        VividMenus.MENUS.register(eventBus);
        VividItems.ITEMS.register(eventBus);
        eventBus.addListener(this::addCreative);
        VividNetwork.init();
        MinecraftForge.EVENT_BUS.addListener(AdvancedSlaughterhouseExpectationCache::onServerStarted);
        MinecraftForge.EVENT_BUS.addListener(AdvancedSlaughterhouseExpectationCache::onServerStopped);
        eventBus.addGenericListener(GTRecipeType.class, this::registerRecipeTypes);
        eventBus.addGenericListener(MachineDefinition.class, this::registerMachines);
        eventBus.addGenericListener(CoverDefinition.class, this::registerCovers);
        eventBus.addGenericListener(RecipeConditionType.class, this::registerRecipeConditions);
        eventBus.addListener(this::loadComplete);
    }

    private void loadComplete(FMLLoadCompleteEvent event) {
        event.enqueueWork(SpaceElevatorMainframeStructure::patch);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().location().equals(new ResourceLocation("gtceu", "infinite_potential"))) {
            event.accept(new ItemStack(VividItems.PLATE_FIELD_SHAPE.get()),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    private void registerRecipeTypes(GTCEuAPI.RegisterEvent<ResourceLocation, GTRecipeType> event) {
        VividRecipeTypes.init();
    }

    private void registerMachines(GTCEuAPI.RegisterEvent<ResourceLocation, MachineDefinition> event) {
        VividMachines.init();
    }

    private void registerCovers(GTCEuAPI.RegisterEvent<ResourceLocation, CoverDefinition> event) {
        VividCovers.init();
    }

    private void registerRecipeConditions(GTCEuAPI.RegisterEvent<ResourceLocation, RecipeConditionType<?>> event) {
        VividRecipeConditions.init();
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

    /** 模块等级显示用罗马数字：1 -> I，2 -> II，3 -> III。 */
    public static String toRoman(int tier) {
        return switch (tier) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            default -> Integer.toString(tier);
        };
    }
}
