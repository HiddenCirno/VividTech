package com.vividtech.common.recipe;

import com.vividtech.common.data.VividItems;
import com.vividtech.common.data.VividMachines;

import org.gtlcore.gtlcore.common.data.GTLMaterials;
import org.gtlcore.gtlcore.common.data.machines.MultiBlockMachineA;
import org.gtlcore.gtlcore.utils.Registries;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.common.data.GTItems.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.ASSEMBLY_LINE_RECIPES;
import static com.vividtech.common.data.VividRecipeTypes.ENTROPY_MANIPULATION_RECIPES;

public class EntropyInverterRecipes {

    private static final int CIRCUIT_MOLTEN_TO_LIQUID = 1;
    private static final int CIRCUIT_MOLTEN_TO_SOLID = 2;
    private static final int CIRCUIT_PLASMA_TO_FLUID = 3;
    private static final int CIRCUIT_PLASMA_TO_SOLID = 4;
    private static final int CIRCUIT_FLUID_TO_PLASMA = 5;

    public static void init(Consumer<FinishedRecipe> provider) {
        addEntropyInverterRecipe(provider);
        addPlateFieldShapeRecipe(provider);
        addEntropyManipulationRecipes(provider);
    }

    private static void addEntropyInverterRecipe(Consumer<FinishedRecipe> provider) {
        ASSEMBLY_LINE_RECIPES.recipeBuilder("entropy_inverter")
                .inputItems(Registries.getItemStack("gtceu:quantanium_frame", 64))
                .inputItems(MultiBlockMachineA.PLASMA_CONDENSER.asStack(64))
                .inputItems(MultiBlockMachineA.COOLING_TOWER.asStack(16))
                .inputItems(MultiBlockMachineA.CRYSTALLINE_INFINITY.asStack(16))
                .inputItems(Registries.getItemStack("kubejs:plasma_containment_cell", 64))
                .inputItems(Registries.getItemStack("kubejs:bose_einstein_cooling_container", 64))
                .inputItems(FLUID_REGULATOR_UEV, 64)
                .inputItems(FIELD_GENERATOR_UHV, 64)
                .inputItems(FIELD_GENERATOR_UEV, 32)
                .inputItems(EMITTER_UHV, 32)
                .inputItems(EMITTER_UEV, 16)
                .inputItems(CustomTags.UV_CIRCUITS, 64)
                .inputItems(CustomTags.UHV_CIRCUITS, 32)
                .inputItems(CustomTags.UEV_CIRCUITS, 16)
                .inputItems(Registries.getItemStack("gtceu:neutronium_nanoswarm", 16))
                .inputItems(Registries.getItemStack("gtceu:vibranium_nanoswarm", 16))
                .inputFluids(GTLMaterials.MutatedLivingSolder.getFluid(5760))
                .inputFluids(GTLMaterials.Dalisenite.getFluid(5760))
                .inputFluids(GTLMaterials.Infuscolium.getFluid(5760))
                .inputFluids(GTLMaterials.DegenerateRhenium.getFluid(5760))
                .outputItems(VividMachines.ENTROPY_INVERTER)
                .EUt(VA[UIV]).duration(2400)
                .stationResearch(b -> b
                        .researchStack(MultiBlockMachineA.COOLING_TOWER.asStack())
                        .dataStack(TOOL_DATA_MODULE.asStack())
                        .EUt(VA[UIV])
                        .CWUt(512, 2048000))
                .save(provider);
    }

    private static void addPlateFieldShapeRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("plate_field_shape")
                .inputItems(ChemicalHelper.get(TagPrefix.plate, GTMaterials.PolyphenyleneSulfide), 2)
                .inputItems(ChemicalHelper.get(TagPrefix.plate, GTMaterials.Polybenzimidazole), 2)
                .inputItems(FIELD_GENERATOR_UV)
                .inputItems(SHAPE_MOLD_PLATE)
                .outputItems(VividItems.PLATE_FIELD_SHAPE.get())
                .EUt(30720).duration(200)
                .save(provider);
    }

    private static void addEntropyManipulationRecipes(Consumer<FinishedRecipe> provider) {
        for (Material material : GTCEuAPI.materialManager.getRegisteredMaterials()) {
            if (!material.hasFluid()) {
                continue;
            }

            Fluid molten = material.getFluid(FluidStorageKeys.MOLTEN);
            if (molten != null) {
                Fluid liquid = material.getFluid(FluidStorageKeys.LIQUID);
                if (liquid != null && liquid != molten) {
                    ENTROPY_MANIPULATION_RECIPES
                            .recipeBuilder("molten_" + material.getName() + "_to_liquid")
                            .circuitMeta(CIRCUIT_MOLTEN_TO_LIQUID)
                            .inputFluids(material.getFluid(FluidStorageKeys.MOLTEN, 144))
                            .outputFluids(material.getFluid(FluidStorageKeys.LIQUID, 144))
                            .EUt(VA[ZPM]).duration(200)
                            .save(provider);
                }
                addShapeRecipes(provider, material, FluidStorageKeys.MOLTEN, "molten",
                        CIRCUIT_MOLTEN_TO_SOLID);
            }

            Fluid plasma = material.getFluid(FluidStorageKeys.PLASMA);
            if (plasma != null) {
                FluidStorageKey regularKey = regularFluidKey(material);
                if (regularKey != null) {
                    ENTROPY_MANIPULATION_RECIPES
                            .recipeBuilder("plasma_" + material.getName() + "_to_"
                                    + regularKey.getResourceLocation().getPath())
                            .circuitMeta(CIRCUIT_PLASMA_TO_FLUID)
                            .inputFluids(material.getFluid(FluidStorageKeys.PLASMA, 144))
                            .outputFluids(material.getFluid(regularKey, 144))
                            .EUt(VA[ZPM]).duration(200)
                            .save(provider);

                    ENTROPY_MANIPULATION_RECIPES
                            .recipeBuilder("fluid_" + material.getName() + "_to_plasma")
                            .circuitMeta(CIRCUIT_FLUID_TO_PLASMA)
                            .inputFluids(material.getFluid(regularKey, 144))
                            .outputFluids(material.getFluid(FluidStorageKeys.PLASMA, 144))
                            .EUt(VA[ZPM]).duration(200)
                            .save(provider);
                }
                addShapeRecipes(provider, material, FluidStorageKeys.PLASMA, "plasma",
                        CIRCUIT_PLASMA_TO_SOLID);
            }
        }
    }

    /**
     * 等离子体的常规输出优先取主流体（液态/气态）；主流体是等离子体时，
     * 退回到液态、气态。没有常规流体的等离子体不生成液态线。
     */
    private static FluidStorageKey regularFluidKey(Material material) {
        FluidProperty property = material.getProperty(PropertyKey.FLUID);
        if (property == null) {
            return null;
        }
        FluidStorageKey primary = property.getPrimaryKey();
        if (primary != null && primary != FluidStorageKeys.PLASMA && primary != FluidStorageKeys.MOLTEN &&
                material.getFluid(primary) != null) {
            return primary;
        }
        if (material.getFluid(FluidStorageKeys.LIQUID) != null) {
            return FluidStorageKeys.LIQUID;
        }
        if (material.getFluid(FluidStorageKeys.GAS) != null) {
            return FluidStorageKeys.GAS;
        }
        return null;
    }

    private static void addShapeRecipes(Consumer<FinishedRecipe> provider, Material material,
                                        FluidStorageKey sourceKey, String sourceId, int circuit) {
        addShapeRecipe(provider, material, sourceKey, sourceId, TagPrefix.ingot, "ingot",
                Registries.getItemStack("kubejs:ingot_field_shape"), circuit);
        addShapeRecipe(provider, material, sourceKey, sourceId, TagPrefix.plate, "plate",
                new ItemStack(VividItems.PLATE_FIELD_SHAPE.get()), circuit);
    }

    private static void addShapeRecipe(Consumer<FinishedRecipe> provider, Material material,
                                       FluidStorageKey sourceKey, String sourceId, TagPrefix prefix,
                                       String shapeId, ItemStack fieldShape, int circuit) {
        if (fieldShape.isEmpty()) {
            return;
        }
        ItemStack output = ChemicalHelper.get(prefix, material);
        if (output.isEmpty()) {
            return;
        }
        // TagPrefix 的 material amount 以 GTValues.M 为单位，配方流体以 mB（GTValues.L）为单位。
        long amount = prefix.getMaterialAmount(material) * L / M;
        if (amount <= 0) {
            return;
        }

        ENTROPY_MANIPULATION_RECIPES
                .recipeBuilder(sourceId + "_" + material.getName() + "_to_" + shapeId)
                .circuitMeta(circuit)
                .notConsumable(fieldShape.copy())
                .inputFluids(material.getFluid(sourceKey, amount))
                .outputItems(output)
                .EUt(VA[ZPM]).duration(200)
                .save(provider);
    }
}
