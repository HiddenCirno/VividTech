package com.vividtech.common.recipe;

import com.vividtech.common.data.VividMachines;

import org.gtlcore.gtlcore.utils.Registries;

import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.common.data.GTItems.*;
import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.ASSEMBLY_LINE_RECIPES;
import static org.gtlcore.gtlcore.common.data.GTLMaterials.HastelloyX78;
import static org.gtlcore.gtlcore.common.data.GTLMaterials.MutatedLivingSolder;

public class MatterReassemblerRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        ASSEMBLY_LINE_RECIPES.recipeBuilder("superenergy_matter_reassembler")
                .inputItems(VividMachines.ATOMIC_RECONSTRUCTOR.asStack(16))
                .inputItems(EMITTER_UV, 16)
                .inputItems(EMITTER_UHV, 8)
                .inputItems(EMITTER_UEV, 4)
                .inputItems(FIELD_GENERATOR_UV, 16)
                .inputItems(FIELD_GENERATOR_UHV, 8)
                .inputItems(FIELD_GENERATOR_UEV, 4)
                .inputItems(Registries.getItemStack("gtceu:neutronium_nanoswarm", 4))
                .inputItems(CustomTags.UHV_CIRCUITS, 8)
                .inputItems(CustomTags.UEV_CIRCUITS, 4)
                .inputFluids(MutatedLivingSolder.getFluid(2304))
                .inputFluids(Naquadria.getFluid(2304))
                .inputFluids(UraniumRhodiumDinaquadide.getFluid(2304))
                .inputFluids(HastelloyX78.getFluid(1296))
                .outputItems(VividMachines.SUPERENERGY_MATTER_REASSEMBLER)
                .EUt(VA[UEV]).duration(120)
                .stationResearch(b -> b
                        .researchStack(VividMachines.ATOMIC_RECONSTRUCTOR.asStack())
                        .dataStack(TOOL_DATA_MODULE.asStack())
                        .EUt(VA[UEV])
                        .CWUt(256, 1024000))
                .save(provider);
    }
}
