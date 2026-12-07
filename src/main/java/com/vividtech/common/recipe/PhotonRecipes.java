package com.vividtech.common.recipe;

import com.vividtech.common.data.VividMachines;

import org.gtlcore.gtlcore.utils.Registries;

import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.*;
import static com.gregtechceu.gtceu.common.data.GTItems.*;
import static com.gregtechceu.gtceu.common.data.GTMachines.LASER_ENGRAVER;
import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.ASSEMBLY_LINE_RECIPES;
import static org.gtlcore.gtlcore.common.data.GTLMaterials.Lafium;
import static org.gtlcore.gtlcore.common.data.GTLMaterials.MutatedLivingSolder;
import static org.gtlcore.gtlcore.common.data.GTLMaterials.Taranium;
import static com.vividtech.common.data.VividRecipeTypes.PHOTON_MANIPULATION_RECIPES;

public class PhotonRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        registerPhotonWafers(provider);
        registerMachine(provider);
    }

    /**
     * 把长晶与切割合并为单步。输入沿用基础晶圆对应的长晶配方，
     * 产出为普通切割的两倍，UV 电压、10 秒。
     */
    private static void registerPhotonWafers(Consumer<FinishedRecipe> provider) {
        PHOTON_MANIPULATION_RECIPES.recipeBuilder("silicon_wafer")
                .inputItems(dust, Silicon, 32)
                .inputItems(dustSmall, GalliumArsenide)
                .outputItems(SILICON_WAFER, 32)
                .EUt(VA[UV]).duration(200)
                .save(provider);

        PHOTON_MANIPULATION_RECIPES.recipeBuilder("phosphorus_wafer")
                .inputItems(dust, Silicon, 64)
                .inputItems(dust, Phosphorus, 8)
                .inputItems(dustSmall, GalliumArsenide, 2)
                .inputFluids(Nitrogen.getFluid(8000))
                .outputItems(PHOSPHORUS_WAFER, 64)
                .EUt(VA[UV]).duration(200)
                .save(provider);

        PHOTON_MANIPULATION_RECIPES.recipeBuilder("naquadah_wafer")
                .inputItems(block, Silicon, 16)
                .inputItems(ingot, Naquadah)
                .inputItems(dust, GalliumArsenide)
                .inputFluids(Argon.getFluid(8000))
                .outputItems(NAQUADAH_WAFER, 64)
                .outputItems(NAQUADAH_WAFER, 64)
                .EUt(VA[UV]).duration(200)
                .save(provider);

        PHOTON_MANIPULATION_RECIPES.recipeBuilder("neutronium_wafer")
                .circuitMeta(1)
                .inputItems(block, Silicon, 32)
                .inputItems(ingot, Neutronium, 4)
                .inputItems(dust, GalliumArsenide, 2)
                .inputFluids(Xenon.getFluid(8000))
                .outputItems(NEUTRONIUM_WAFER, 64)
                .outputItems(NEUTRONIUM_WAFER, 64)
                .outputItems(NEUTRONIUM_WAFER, 64)
                .EUt(VA[UV]).duration(200)
                .save(provider);

        PHOTON_MANIPULATION_RECIPES.recipeBuilder("rutherfordium_neutronium_wafer")
                .circuitMeta(2)
                .inputItems(block, Silicon, 32)
                .inputItems(ingot, Neutronium, 4)
                .inputItems(dust, GalliumArsenide, 2)
                .inputItems(dust, Rutherfordium, 4)
                .inputFluids(Xenon.getFluid(8000))
                .inputFluids(Radon.getFluid(8000))
                .outputItems(Registries.getItemStack("kubejs:rutherfordium_neutronium_wafer", 64))
                .outputItems(Registries.getItemStack("kubejs:rutherfordium_neutronium_wafer", 64))
                .outputItems(Registries.getItemStack("kubejs:rutherfordium_neutronium_wafer", 64))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        PHOTON_MANIPULATION_RECIPES.recipeBuilder("taranium_wafer")
                .inputItems(block, Silicon, 64)
                .inputItems(ingot, Taranium, 8)
                .inputItems(dust, GalliumArsenide, 4)
                .inputFluids(Radon.getFluid(16000))
                .outputItems(Registries.getItemStack("kubejs:taranium_wafer", 64))
                .outputItems(Registries.getItemStack("kubejs:taranium_wafer", 64))
                .outputItems(Registries.getItemStack("kubejs:taranium_wafer", 64))
                .outputItems(Registries.getItemStack("kubejs:taranium_wafer", 64))
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }

    private static void registerMachine(Consumer<FinishedRecipe> provider) {
        ASSEMBLY_LINE_RECIPES.recipeBuilder("precision_photon_manipulator")
                .inputItems(LASER_ENGRAVER[UHV].asStack(8))
                .inputItems(LASER_ENGRAVER[UEV].asStack(4))
                .inputItems(EMITTER_UV, 16)
                .inputItems(EMITTER_UHV, 8)
                .inputItems(EMITTER_UEV, 4)
                .inputItems(Registries.getItemStack("gtceu:glowstone_nanoswarm", 4))
                .inputItems(CustomTags.UHV_CIRCUITS, 8)
                .inputItems(CustomTags.UEV_CIRCUITS, 4)
                .inputFluids(MutatedLivingSolder.getFluid(2304))
                .inputFluids(Platinum.getFluid(2304))
                .inputFluids(Rhodium.getFluid(2304))
                .inputFluids(Lafium.getFluid(1296))
                .outputItems(VividMachines.PRECISION_PHOTON_MANIPULATOR)
                .EUt(VA[UEV]).duration(1200)
                .stationResearch(b -> b
                        .researchStack(LASER_ENGRAVER[UEV].asStack())
                        .dataStack(TOOL_DATA_MODULE.asStack())
                        .EUt(VA[UEV])
                        .CWUt(256, 1024000))
                .save(provider);
    }
}
