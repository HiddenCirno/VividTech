package com.vividtech.common.recipe;

import org.gtlcore.gtlcore.common.data.GTLMaterials;
import org.gtlcore.gtlcore.utils.Registries;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.vividtech.common.data.VividRecipeTypes.SUBATOMIC_REASSEMBLY_RECIPES;

public class SubatomicReassemblyRecipes {

    private static final TagKey<Item> VEIN_ESSENCE_TAG = TagKey.create(
            net.minecraft.core.registries.Registries.ITEM,
            new ResourceLocation("kubjes", "vein_essence"));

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

        // 精金化合物粉 → 精金粉。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("adamantine_compounds_to_adamantine")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.AdamantineCompounds))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Adamantine))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 高铼酸双（乙烯二硫代）四硒富瓦烯：Re1 C10 H8 S4 Se4 O4，按单分子式直接重组。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("bisethylenedithiotetraselenafulvalene_perrhenate")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Rhenium))
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Carbon), 10)
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Sulfur), 4)
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Selenium), 4)
                .inputFluids(GTMaterials.Hydrogen.getFluid(8000))
                .inputFluids(GTMaterials.Oxygen.getFluid(4000))
                .outputItems(ChemicalHelper.get(TagPrefix.dust,
                        GTLMaterials.BisethylenedithiotetraselenafulvalenePerrhenate))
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

        // 64x 深板岩粉 → 基岩。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("deepslate_dust_to_bedrock")
                .circuitMeta(2)
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Deepslate), 64)
                .outputItems(new ItemStack(Items.BEDROCK))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 基岩粉 → 基岩气。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("bedrock_dust_to_bedrock_gas")
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Bedrock))
                .outputFluids(GTLMaterials.BedrockGas.getFluid(1000))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 紫外电压研磨基岩，10 秒。
        GTRecipeTypes.MACERATOR_RECIPES.recipeBuilder("bedrock_dust")
                .inputItems(new ItemStack(Items.BEDROCK))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Bedrock))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 液态精金 + 液态中子素 + 氦-3 → 浓缩塔兰金属的液氦-3。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("taranium_enriched_liquid_helium_3")
                .inputFluids(GTLMaterials.Adamantine.getFluid(1000))
                .inputFluids(GTMaterials.Neutronium.getFluid(1000))
                .inputFluids(GTMaterials.Helium3.getFluid(1000))
                .outputFluids(GTLMaterials.TaraniumEnrichedLiquidHelium3.getFluid(1000))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 富塔兰金属的氦-4 + 活性炭粉 → 塔兰粉。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("taranium_dust_from_rich_helium_4")
                .inputFluids(GTLMaterials.TaraniumRichLiquidHelium4.getFluid(1000))
                .inputItems(ChemicalHelper.get(TagPrefix.dust, GTMaterials.ActivatedCarbon))
                .outputItems(ChemicalHelper.get(TagPrefix.dust, GTLMaterials.Taranium))
                .EUt(VA[UV]).duration(200)
                .save(provider);

        // 64x 对应矿石粉 + 4B 8级净化水 → 4B 矿石泡沫。
        addOreFrontRecipe(provider, GTMaterials.Almandine, GTLMaterials.AlmandineFront);
        addOreFrontRecipe(provider, GTMaterials.Chalcopyrite, GTLMaterials.ChalcopyriteFront);
        addOreFrontRecipe(provider, GTMaterials.Grossular, GTLMaterials.GrossularFront);
        addOreFrontRecipe(provider, GTMaterials.Monazite, GTLMaterials.MonaziteFront);
        addOreFrontRecipe(provider, GTMaterials.Nickel, GTLMaterials.NickelFront);
        addOreFrontRecipe(provider, GTMaterials.Platinum, GTLMaterials.PlatinumFront);
        addOreFrontRecipe(provider, GTMaterials.Pyrope, GTLMaterials.PyropeFront);
        addOreFrontRecipe(provider, GTMaterials.Redstone, GTLMaterials.RedstoneFront);
        addOreFrontRecipe(provider, GTMaterials.Spessartine, GTLMaterials.SpessartineFront);
        addOreFrontRecipe(provider, GTMaterials.Sphalerite, GTLMaterials.SphaleriteFront);
        addOreFrontRecipe(provider, GTMaterials.Pentlandite, GTLMaterials.PentlanditeFront);
        addOreFrontRecipe(provider, GTMaterials.NaquadahEnriched, GTLMaterials.EnrichedNaquadahFront);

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

        addVeinEssenceRecipes(provider);

        // 任意矿脉精华 + 陨石粉 + 下界之星粉 + 生物质 + 无菌培养基 → 宇宙精华。
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder("space_essence")
                .inputItems(VEIN_ESSENCE_TAG, 64)
                .inputItems(Registries.getItemStack("ae2:sky_dust", 64))
                .inputItems(Registries.getItemStack("gtceu:nether_star_dust", 8))
                .inputFluids(GTMaterials.Biomass.getFluid(10000))
                .inputFluids(GTMaterials.SterileGrowthMedium.getFluid(10000))
                .outputItems(Registries.getItemStack("kubejs:space_essence", 64))
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }

    private record VeinEssence(String id, Material ore) {}

    private static void addVeinEssenceRecipes(Consumer<FinishedRecipe> provider) {
        addVeinEssenceRecipes(provider, 1, List.of(
                new VeinEssence("olivine_vein_essence", GTMaterials.Bentonite),
                new VeinEssence("sapphire_vein_essence", GTMaterials.Almandine),
                new VeinEssence("iron_vein_essence", GTMaterials.Goethite),
                new VeinEssence("lubricant_vein_essence", GTMaterials.Soapstone),
                new VeinEssence("manganese_vein_ow_essence", GTMaterials.Grossular),
                // 铜锡矿脉使用锡侧的锡石，避免与铜矿脉的黄铜矿粉共用同一组输入。
                new VeinEssence("copper_tin_vein_essence", GTMaterials.Cassiterite),
                new VeinEssence("coal_vein_essence", GTMaterials.Coal),
                new VeinEssence("copper_vein_essence", GTMaterials.Chalcopyrite),
                new VeinEssence("magnetite_vein_ow_essence", GTMaterials.Magnetite),
                new VeinEssence("lapis_vein_essence", GTMaterials.Lazurite),
                new VeinEssence("galena_vein_essence", GTMaterials.Galena),
                new VeinEssence("mica_vein_essence", GTMaterials.Kyanite),
                new VeinEssence("cassiterite_vein_essence", GTMaterials.Tin),
                new VeinEssence("garnet_vein_essence", GTMaterials.GarnetRed),
                new VeinEssence("mineral_sand_vein_essence", GTMaterials.BasalticMineralSand),
                new VeinEssence("salts_vein_essence", GTMaterials.RockSalt),
                new VeinEssence("redstone_vein_ow_essence", GTMaterials.Redstone),
                new VeinEssence("apatite_vein_essence", GTMaterials.Apatite),
                new VeinEssence("garnet_tin_vein_essence", GTMaterials.CassiteriteSand),
                new VeinEssence("oilsands_vein_essence", GTMaterials.Oilsands),
                new VeinEssence("diamond_vein_essence", GTMaterials.Graphite),
                new VeinEssence("nickel_vein_essence", GTMaterials.Garnierite)));

        addVeinEssenceRecipes(provider, 2, List.of(
                new VeinEssence("tetrahedrite_vein_essence", GTMaterials.Tetrahedrite),
                new VeinEssence("monazite_vein_essence", GTMaterials.Bastnasite),
                new VeinEssence("redstone_vein_essence", GTMaterials.Redstone),
                new VeinEssence("saltpeter_vein_essence", GTMaterials.Saltpeter),
                new VeinEssence("beryllium_vein_essence", GTMaterials.Beryllium),
                new VeinEssence("manganese_vein_essence", GTMaterials.Grossular),
                new VeinEssence("molybdenum_vein_essence", GTMaterials.Wulfenite),
                new VeinEssence("banded_iron_vein_essence", GTMaterials.Goethite),
                new VeinEssence("certus_quartz_essence", GTMaterials.Quartzite),
                new VeinEssence("topaz_vein_essence", GTMaterials.BlueTopaz),
                new VeinEssence("nether_quartz_vein_essence", GTMaterials.NetherQuartz),
                new VeinEssence("sulfur_vein_essence", GTMaterials.Sulfur)));

        addVeinEssenceRecipes(provider, 3, List.of(
                new VeinEssence("magnetite_vein_end_essence", GTMaterials.Magnetite),
                new VeinEssence("bauxite_vein_end_essence", GTMaterials.Bauxite),
                new VeinEssence("sheldonite_vein_essence", GTMaterials.Bornite),
                new VeinEssence("scheelite_vein_essence", GTMaterials.Scheelite),
                new VeinEssence("pitchblende_vein_end_essence", GTMaterials.Pitchblende),
                new VeinEssence("naquadah_vein_essence", GTMaterials.Naquadah)));
    }

    private static void addVeinEssenceRecipes(Consumer<FinishedRecipe> provider, int circuit,
                                              List<VeinEssence> entries) {
        ItemStack essence = Registries.getItemStack("kubejs:essence");
        if (essence.isEmpty()) {
            return;
        }
        for (VeinEssence entry : entries) {
            ItemStack dust = ChemicalHelper.get(TagPrefix.dust, entry.ore());
            if (dust.isEmpty()) {
                continue;
            }
            ItemStack output = Registries.getItemStack("kubejs:" + entry.id(), 64);
            if (output.isEmpty()) {
                continue;
            }
            SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder(entry.id() + "_from_ore")
                    .circuitMeta(circuit)
                    .inputItems(dust, 64)
                    .inputItems(essence.copy())
                    .inputFluids(GTMaterials.Biomass.getFluid(10000))
                    .outputItems(output)
                    .EUt(VA[UV]).duration(200)
                    .save(provider);
        }
    }

    private static void addOreFrontRecipe(Consumer<FinishedRecipe> provider, Material ore, Material front) {
        ItemStack dust = ChemicalHelper.get(TagPrefix.dust, ore);
        if (dust.isEmpty()) {
            return;
        }
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder(front.getName() + "_from_dust")
                .inputItems(dust, 64)
                .inputFluids(GTLMaterials.GradePurifiedWater8.getFluid(4000))
                .outputFluids(front.getFluid(4000))
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }

    private static void addStoneDustRecipe(Consumer<FinishedRecipe> provider, Material material, ItemStack block) {
        ItemStack dust = ChemicalHelper.get(TagPrefix.dust, material);
        if (dust.isEmpty()) {
            return;
        }
        SUBATOMIC_REASSEMBLY_RECIPES.recipeBuilder(material.getName() + "_dust_to_block")
                .circuitMeta(1)
                .inputItems(dust)
                .outputItems(block)
                .EUt(VA[UV]).duration(200)
                .save(provider);
    }
}
