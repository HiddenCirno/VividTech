package com.vividtech.common.recipe;

import org.gtlcore.gtlcore.common.data.GTLMaterials;
import org.gtlcore.gtlcore.utils.Registries;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.vividtech.common.data.VividRecipeTypes.SUBATOMIC_REASSEMBLY_RECIPES;

public class SubatomicReassemblyRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        // Block Conversion Room mappings, moved to a proper recipe type.
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("grass_block_to_moss_block")
                .inputItems(new ItemStack(Blocks.GRASS_BLOCK))
                .outputItems(new ItemStack(Blocks.MOSS_BLOCK))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("moss_block_to_sculk")
                .inputItems(new ItemStack(Blocks.MOSS_BLOCK))
                .outputItems(new ItemStack(Blocks.SCULK))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("calcium_block_to_bone_block")
                .inputItems(new ItemStack(ChemicalHelper.getBlock(TagPrefix.block, GTMaterials.Calcium)))
                .outputItems(new ItemStack(Blocks.BONE_BLOCK))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("bone_block_to_essence_block")
                .inputItems(new ItemStack(Blocks.BONE_BLOCK))
                .outputItems(Registries.getItemStack("kubejs:essence_block"))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("oak_log_to_crimson_stem")
                .inputItems(new ItemStack(Blocks.OAK_LOG))
                .outputItems(new ItemStack(Blocks.CRIMSON_STEM))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("birch_log_to_warped_stem")
                .inputItems(new ItemStack(Blocks.BIRCH_LOG))
                .outputItems(new ItemStack(Blocks.WARPED_STEM))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("infused_obsidian_to_charged_draconium_block")
                .inputItems(Registries.getItemStack("kubejs:infused_obsidian"))
                .outputItems(Registries.getItemStack("kubejs:draconium_block_charged"))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("liquid_experience_to_dragon_breath")
                .inputFluids(GTLMaterials.XpJuice.getFluid(1000))
                .notConsumable(new ItemStack(Items.DRAGON_BREATH))
                .outputFluids(GTLMaterials.DragonBreath.getFluid(1000))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("raw_chicken_to_egg")
                .inputItems(new ItemStack(Items.CHICKEN))
                .outputItems(new ItemStack(Items.EGG))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("dragon_egg")
                .inputItems(new ItemStack(Items.EGG, 16))
                .inputItems(Registries.getItemStack("kubejs:warped_ender_pearl", 64))
                .inputFluids(GTLMaterials.Enderium.getFluid(1000))
                .inputFluids(GTLMaterials.DragonBreath.getFluid(1000))
                .outputItems(new ItemStack(Items.DRAGON_EGG))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 柴隆纤维：C14H6N2O2，按单分子式直接重组。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("zylon_dust")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Carbon), 14)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(2000))
                .inputFluids(GTMaterials.Oxygen.getFluid(2000))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Zylon))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 碧玉粉 → 纯镃粉。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("jasper_dust_to_purified_tengam_dust")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Jasper))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.PurifiedTengam))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 富勒烯粉 → 富勒烯聚合物基体粉。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("fullerene_to_fullerene_polymer_matrix_pulp_dust")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Fullerene))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.FullerenePolymerMatrixPulp))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 石头粉 → 对应石头。
        addStoneDustRecipe(provider, GTMaterials.Stone, new ItemStack(Blocks.STONE));
        addStoneDustRecipe(provider, GTMaterials.Granite, new ItemStack(Blocks.GRANITE));
        addStoneDustRecipe(provider, GTMaterials.GraniteRed, new ItemStack(GTBlocks.RED_GRANITE.get()));
        addStoneDustRecipe(provider, GTMaterials.Diorite, new ItemStack(Blocks.DIORITE));
        addStoneDustRecipe(provider, GTMaterials.Andesite, new ItemStack(Blocks.ANDESITE));
        addStoneDustRecipe(provider, GTMaterials.Deepslate, new ItemStack(Blocks.DEEPSLATE));
        addStoneDustRecipe(provider, GTMaterials.Basalt, new ItemStack(Blocks.BASALT));
        addStoneDustRecipe(provider, GTMaterials.Marble, new ItemStack(GTBlocks.MARBLE.get()));
        addStoneDustRecipe(provider, GTMaterials.Calcite, new ItemStack(Blocks.CALCITE));
        addStoneDustRecipe(provider, GTMaterials.Endstone, new ItemStack(Blocks.END_STONE));
        addStoneDustRecipe(provider, GTMaterials.Netherrack, new ItemStack(Blocks.NETHERRACK));

        // 幽匿脉络 → 液态回响。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("sculk_vein_to_echo_shard")
                .inputItems(new ItemStack(Items.SCULK_VEIN, 100))
                .inputFluids(GTLMaterials.XpJuice.getFluid(1000))
                .inputFluids(GTLMaterials.UnknowWater.getFluid(1000))
                .outputFluids(GTMaterials.EchoShard.getFluid(10000))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 液态回响 → 幽匿脉络。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("echo_shard_to_sculk_vein")
                .inputFluids(GTMaterials.EchoShard.getFluid(20))
                .outputItems(new ItemStack(Items.SCULK_VEIN))
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }

    private static void addStoneDustRecipe(Consumer<FinishedRecipe> provider, Material material, ItemStack block) {
        ItemStack dust = ChemicalHelper.get(TagPrefix.dust, material);
        if (dust.isEmpty()) {
            return;
        }
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder(material.getName() + "_dust_to_block")
                .inputItems(dust)
                .outputItems(block)
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }
}
