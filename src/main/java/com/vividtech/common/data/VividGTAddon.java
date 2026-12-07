package com.vividtech.common.data;

import com.vividtech.VividTech;
import com.vividtech.common.machine.multiblock.electric.AtmosphericCollectionUnitMachine;
import com.vividtech.common.recipe.EntropyInverterRecipes;
import com.vividtech.common.recipe.MatterReassemblerRecipes;
import com.vividtech.common.recipe.PhotonRecipes;
import com.vividtech.common.recipe.SubatomicReassemblyRecipes;
import com.vividtech.common.recipe.condition.AvaritiaPersonalDimensionCondition;

import com.hepdd.gtmthings.data.CustomItems;

import org.gtlcore.gtlcore.common.data.GTLBlocks;
import org.gtlcore.gtlcore.common.data.GTLItems;
import org.gtlcore.gtlcore.common.data.GTLMachines;
import org.gtlcore.gtlcore.common.data.GTLMaterials;
import org.gtlcore.gtlcore.common.data.machines.AdvancedMultiBlockMachineA;
import org.gtlcore.gtlcore.common.data.machines.AdvancedMultiBlockMachineB;
import org.gtlcore.gtlcore.common.data.machines.MultiBlockMachineA;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.common.data.GCyMRecipeTypes;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.data.machines.GTResearchMachines;
import com.gregtechceu.gtceu.common.item.IntCircuitBehaviour;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;

import com.lowdragmc.lowdraglib.side.fluid.FluidStack;

import com.tterrag.registrate.util.entry.ItemEntry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.LV;
import static com.gregtechceu.gtceu.api.GTValues.VA;
import static com.gregtechceu.gtceu.common.registry.GTRegistration.REGISTRATE;

@GTAddon
public class VividGTAddon implements IGTAddon {

    @Override
    public String addonModId() {
        return VividTech.MOD_ID;
    }

    @Override
    public GTRegistrate getRegistrate() {
        return REGISTRATE;
    }

    @Override
    public void initializeAddon() {
        // VividMachines is initialised from the mod constructor, before GTCEu freezes its registries.
    }

    @Override
    public void removeRecipes(Consumer<ResourceLocation> consumer) {
        // The auto-generated hammers take the whole rod tag as input. KubeJS legacy rods are
        // tag members, so an old pattern that makes a KubeJS long rod could be hijacked by the
        // GT recipe and output the GT item instead. Remove them and add exact-GT-item versions
        // below; KubeJS patterns then only match their original KubeJS recipes.
        consumer.accept(GTCEu.id("hammer_netherite_rod_to_long_rod"));
        consumer.accept(GTCEu.id("hammer_magnetized_netherite_rod_to_long_rod"));
    }

    @Override
    public void addRecipes(Consumer<FinishedRecipe> provider) {
        PhotonRecipes.init(provider);
        MatterReassemblerRecipes.init(provider);
        SubatomicReassemblyRecipes.init(provider);
        EntropyInverterRecipes.init(provider);

        VanillaRecipeHelper.addShapelessRecipe(provider, VividTech.id("pattern_box_advanced"),
                VividMachines.PATTERN_BOX_ADVANCED.asStack(),
                GTLItems.PATTERN_BOX.asStack(), IntCircuitBehaviour.stack(0));

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("eye_of_wood")
                .inputItems(new ItemStack(Blocks.BRICKS, 32))
                .inputItems(GTBlocks.CASING_BRONZE_BRICKS.asStack(32))
                .inputItems(new ItemStack(Blocks.LAPIS_BLOCK, 16))
                .inputItems(new ItemStack(Blocks.BOOKSHELF, 16))
                .inputItems(new ItemStack(Blocks.CHISELED_STONE_BRICKS, 8))
                .inputItems(GTItems.EMITTER_LV, 64)
                .inputItems(GTItems.FIELD_GENERATOR_LV, 64)
                .inputItems(CustomTags.LV_CIRCUITS, 64)
                .inputItems(new ItemStack(Items.ENCHANTED_GOLDEN_APPLE))
                .circuitMeta(17)
                .outputItems(VividMachines.EYE_OF_WOOD.asStack())
                .EUt(VA[LV]).duration(20 * 114)
                .save(provider);

        TagKey<Item> copperStorageBlock = TagKey.create(Registries.ITEM,
                new ResourceLocation("forge", "storage_blocks/copper"));
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("dream_elevator")
                .inputItems(new ItemStack(Blocks.BRICKS, 64))
                .inputItems(new ItemStack(Blocks.STONE_BRICKS, 64))
                .inputItems(GTBlocks.CASING_BRONZE_BRICKS.asStack(64))
                .inputItems(TagPrefix.frameGt, GTMaterials.TreatedWood, 64)
                .inputItems(copperStorageBlock, 64)
                .inputItems(CustomTags.LV_CIRCUITS, 64)
                .inputItems(GTItems.EMITTER_LV, 64)
                .inputItems(GTItems.ELECTRIC_MOTOR_LV, 64)
                .inputItems(GTItems.FIELD_GENERATOR_LV, 64)
                .outputItems(VividMachines.DREAM_ELEVATOR.asStack())
                .EUt(30).duration(20 * 600)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("basic_integrated_ore_processor")
                .inputItems(GTMachines.MACERATOR[GTValues.LV], 1)
                .inputItems(GTMachines.CENTRIFUGE[GTValues.LV], 1)
                .inputItems(GTMachines.SIFTER[GTValues.LV], 1)
                .inputItems(GTMachines.CHEMICAL_BATH[GTValues.LV], 1)
                .inputItems(GTItems.ROBOT_ARM_LV, 8)
                .inputItems(GTItems.ELECTRIC_PUMP_LV, 8)
                .inputItems(GTItems.CONVEYOR_MODULE_LV, 8)
                .inputItems(CustomTags.LV_CIRCUITS, 4)
                .inputItems(TagPrefix.plateDouble, GTMaterials.WroughtIron, 16)
                .inputFluids(GTMaterials.TinAlloy.getFluid(2880))
                .outputItems(VividMachines.BASIC_INTEGRATED_ORE_PROCESSOR.asStack())
                .EUt(30).duration(20 * 120)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("creative_steam_input_hatch")
                .inputItems(GTLMachines.LARGE_STEAM_HATCH.asStack(64))
                .inputItems(TagPrefix.frameGt, GTMaterials.Titanium, 16)
                .inputItems(GTItems.FIELD_GENERATOR_HV, 16)
                .inputItems(CustomTags.IV_CIRCUITS, 16)
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(5184))
                .outputItems(VividMachines.CREATIVE_STEAM_INPUT_HATCH.asStack())
                .EUt(GTValues.VA[GTValues.EV])
                .duration(20 * 300)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("dream_elevator_steam_pressurization_module")
                .inputItems(TagPrefix.frameGt, GTMaterials.StainlessSteel, 8)
                .inputItems(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 32)
                .inputItems(TagPrefix.screw, GTMaterials.StainlessSteel, 16)
                .inputItems(GTItems.ELECTRIC_PUMP_HV, 16)
                .inputItems(CustomTags.HV_CIRCUITS, 16)
                .outputItems(VividMachines.PRESSURIZATION_MODULE.asStack())
                .EUt(480).duration(20 * 30)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("dream_elevator_extreme_pressure_subsystem")
                .inputItems(VividMachines.PRESSURIZATION_MODULE.asStack(64))
                .inputItems(VividMachines.CREATIVE_STEAM_INPUT_HATCH.asStack())
                .inputItems(GTItems.FIELD_GENERATOR_EV, 16)
                .inputFluids(GTMaterials.Tungsten.getFluid(2592))
                .outputItems(VividMachines.EXTREME_PRESSURE_SUBSYSTEM.asStack())
                .EUt(GTValues.VA[GTValues.EV])
                .duration(20 * 120)
                .save(provider);

        VanillaRecipeHelper.addShapelessRecipe(provider, "dream_elevator_cleanroom_subsystem",
                VividMachines.CLEANROOM_SUBSYSTEM.asStack(),
                GTMachines.CLEANING_MAINTENANCE_HATCH.asStack());

        VanillaRecipeHelper.addShapelessRecipe(provider,
                VividTech.id("me_ultimate_extended_pattern_buffer"),
                VividMachines.ME_ULTIMATE_EXTENDED_PATTERN_BUFFER.asStack(),
                GTLMachines.GTAEMachines.ME_FINAL_PATTERN_BUFFER.asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, "dream_elevator_gravity_subsystem",
                VividMachines.GRAVITY_SUBSYSTEM.asStack(),
                "ABA", "CDC", "EFE",
                'A', GTItems.ROBOT_ARM_LuV,
                'B', GTItems.FIELD_GENERATOR_LuV,
                'C', GTItems.GRAVI_STAR,
                'D', GTBlocks.MACHINE_CASING_LuV,
                'E', GTItems.GRAVITATION_ENGINE,
                'F', GTItems.FIELD_GENERATOR_LuV);

        addSteamModuleRecipes(provider);
        addPrimitiveMagicEnergyRecipes(provider);
        addCompressedMagicEnergyRecipes(provider);
        addForgingInputBusRecipes(provider);
        addCastingInputHatchRecipes(provider);
        addAutoclaveRecipes(provider);
        addCrystalAggregationRecipes(provider);
        addAtmosphericCollectionRecipes(provider);
        addAtomicReconstructorRecipes(provider);
        addAdvancedSlaughterhouseRecipes(provider);
        addElectricNeutronActivatorRecipe(provider);
        addCelestialAssemblyPlantRecipe(provider);
        addCaelumAssemblyFactoryRecipe(provider);
        addSpaceElevatorMainframeRecipe(provider);
    }

    private static void addSpaceElevatorMainframeRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLY_LINE_RECIPES.recipeBuilder("space_elevator_mainframe")
                .inputItems(GTLBlocks.SPACE_ELEVATOR_MECHANICAL_CASING.asStack(16))
                .inputItems(GTItems.EMITTER_UV, 4)
                .inputItems(GTItems.SENSOR_UV, 4)
                .inputItems(TagPrefix.wireFine, GTMaterials.EnrichedNaquadahTriniumEuropiumDuranide, 64)
                .inputItems(CustomTags.UV_CIRCUITS, 8)
                .inputItems(CustomTags.UHV_CIRCUITS, 4)
                .inputItems(TagPrefix.plateDouble, GTLMaterials.Pikyonium, 8)
                .inputItems(TagPrefix.plateDouble, GTMaterials.RutheniumTriniumAmericiumNeutronate, 8)
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(2880))
                .inputFluids(GTLMaterials.ArtheriumSn.getFluid(2880))
                .inputFluids(GTMaterials.Naquadria.getFluid(1440))
                .outputItems(VividMachines.SPACE_ELEVATOR_MAINFRAME.asStack())
                .stationResearch(b -> b.researchId("vividtech_space_elevator_mainframe")
                        .researchStack(GTResearchMachines.HPCA_ADVANCED_COMPUTATION_COMPONENT.asStack())
                        .dataStack(GTItems.TOOL_DATA_MODULE.asStack())
                        .EUt(VA[GTValues.UHV])
                        .CWUt(256, 256_000))
                .duration(600)
                .EUt(VA[GTValues.UHV])
                .save(provider);
    }

    private static void addCaelumAssemblyFactoryRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLY_LINE_RECIPES.recipeBuilder("caelum_assembly_factory")
                .inputItems(GTMachines.ASSEMBLY_LINE.asStack(64))
                .inputItems(AdvancedMultiBlockMachineB.ADVANCED_ASSEMBLY_LINE.asStack(32))
                .inputItems(AdvancedMultiBlockMachineA.CIRCUIT_ASSEMBLY_LINE.asStack(16))
                .inputItems(MultiBlockMachineA.COMPONENT_ASSEMBLY_LINE.asStack(4))
                .inputItems(GTItems.ROBOT_ARM_ZPM, 64)
                .inputItems(GTItems.ROBOT_ARM_UV, 32)
                .inputItems(GTItems.ROBOT_ARM_UHV, 16)
                .inputItems(GTItems.CONVEYOR_MODULE_ZPM, 64)
                .inputItems(GTItems.CONVEYOR_MODULE_UV, 32)
                .inputItems(GTItems.CONVEYOR_MODULE_UHV, 16)
                .inputItems(TagPrefix.plateDouble, GTLMaterials.Orichalcum, 64)
                .inputItems(CustomTags.UV_CIRCUITS, 64)
                .inputItems(CustomTags.UHV_CIRCUITS, 32)
                .inputItems(CustomTags.UEV_CIRCUITS, 16)
                .inputFluids(GTMaterials.Lubricant.getFluid(16000))
                .inputFluids(GTMaterials.Naquadria.getFluid(9216))
                .inputFluids(GTMaterials.Lawrencium.getFluid(2304))
                .inputFluids(GTLMaterials.MutatedLivingSolder.getFluid(8000))
                .outputItems(VividMachines.CAELUM_ASSEMBLY_FACTORY.asStack())
                .stationResearch(b -> b.researchId("vividtech_caelum_assembly_factory")
                        .researchStack(MultiBlockMachineA.COMPONENT_ASSEMBLY_LINE.asStack())
                        .dataStack(GTItems.TOOL_DATA_MODULE.asStack())
                        .EUt(VA[GTValues.UHV])
                        .CWUt(512, 4_096_000))
                .duration(20 * 300)
                .EUt(VA[GTValues.UHV])
                .save(provider);
    }

    private static void addCelestialAssemblyPlantRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLY_LINE_RECIPES.recipeBuilder("celestial_assembly_plant")
                .inputItems(GTMachines.ASSEMBLY_LINE.asStack(16))
                .inputItems(TagPrefix.frameGt, GTMaterials.NaquadahAlloy, 32)
                .inputItems(CustomTags.IV_CIRCUITS, 64)
                .inputItems(CustomTags.LuV_CIRCUITS, 32)
                .inputItems(CustomTags.ZPM_CIRCUITS, 16)
                .inputItems(CustomTags.UV_CIRCUITS, 8)
                .inputItems(CustomTags.UHV_CIRCUITS, 4)
                .inputItems(GTItems.CONVEYOR_MODULE_IV, 64)
                .inputItems(GTItems.CONVEYOR_MODULE_LuV, 32)
                .inputItems(GTItems.CONVEYOR_MODULE_ZPM, 16)
                .inputItems(GTItems.ROBOT_ARM_IV, 64)
                .inputItems(GTItems.ROBOT_ARM_LuV, 32)
                .inputItems(GTItems.ROBOT_ARM_ZPM, 16)
                .inputItems(GTItems.ENERGY_MODULE, 4)
                .inputFluids(GTMaterials.Duranium.getFluid(2880))
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(2592))
                .inputFluids(GTMaterials.Trinium.getFluid(2304))
                .outputItems(VividMachines.CELESTIAL_ASSEMBLY_PLANT.asStack())
                .stationResearch(b -> b.researchId("vividtech_celestial_assembly_plant")
                        .researchStack(GTMachines.ASSEMBLY_LINE.asStack())
                        .dataStack(GTItems.TOOL_DATA_MODULE.asStack())
                        .EUt(VA[GTValues.UV])
                        .CWUt(256))
                .duration(20 * 120)
                .EUt(VA[GTValues.UV])
                .save(provider);
    }

    private static void addElectricNeutronActivatorRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLY_LINE_RECIPES.recipeBuilder("electric_neutron_activator")
                .inputItems(TagPrefix.frameGt, GTMaterials.TungstenSteel, 32)
                .inputItems(AdvancedMultiBlockMachineB.NEUTRON_ACTIVATOR.asStack(4))
                .inputItems(GTLMachines.NEUTRON_ACCELERATOR[GTValues.EV].asStack(4))
                .inputItems(GTLMachines.NEUTRON_ACCELERATOR[GTValues.IV].asStack(4))
                .inputItems(GTLMachines.NEUTRON_ACCELERATOR[GTValues.LuV].asStack(4))
                .inputItems(CustomTags.LuV_CIRCUITS, 16)
                .inputItems(CustomTags.ZPM_CIRCUITS, 8)
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(10368))
                .inputFluids(GTMaterials.NiobiumTitanium.getFluid(5184))
                .inputFluids(GTMaterials.PCBCoolant.getFluid(12000))
                .outputItems(VividMachines.ELECTRIC_NEUTRON_ACTIVATOR.asStack())
                .stationResearch(b -> b.researchId("vividtech_electric_neutron_activator")
                        .researchStack(AdvancedMultiBlockMachineB.NEUTRON_ACTIVATOR.asStack())
                        .dataStack(GTItems.TOOL_DATA_ORB.asStack())
                        .EUt(VA[GTValues.LuV])
                        .CWUt(32))
                .duration(20 * 60)
                .EUt(GTValues.V[GTValues.LuV])
                .save(provider);
    }

    private static void addAdvancedSlaughterhouseRecipes(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("advanced_slaughterhouse")
                .inputItems(AdvancedMultiBlockMachineB.SLAUGHTERHOUSE.asStack(16))
                .inputItems(TagPrefix.frameGt, GTMaterials.Titanium, 32)
                .inputItems(GTItems.ELECTRIC_PISTON_EV, 16)
                .inputItems(GTItems.ROBOT_ARM_EV, 16)
                .inputItems(TagPrefix.plateDouble, GTMaterials.Titanium, 16)
                .inputItems(CustomTags.EV_CIRCUITS, 16)
                .inputItems(CustomTags.IV_CIRCUITS, 8)
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(2592))
                .outputItems(VividMachines.ADVANCED_SLAUGHTERHOUSE.asStack())
                .EUt(GTValues.VA[GTValues.EV])
                .duration(20 * 60)
                .save(provider);

        // 进阶工业屠宰场没有材料配方；运行配方由配方类型的自定义逻辑动态提供。
    }

    private static void addAtomicReconstructorRecipes(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("atomic_reconstructor")
                .inputItems(TagPrefix.frameGt, GTMaterials.Titanium, 32)
                .inputItems(GTItems.EMITTER_EV, 32)
                .inputItems(GTItems.ELECTRIC_MOTOR_EV, 32)
                .inputItems(CustomItems.WIRELESS_ENERGY_RECEIVE_COVER_EV_4A.get(), 16)
                .inputItems(GTItems.FIELD_GENERATOR_HV, 16)
                .inputItems(CustomTags.IV_CIRCUITS, 16)
                .inputFluids(GTMaterials.SolderingAlloy.getFluid(5184))
                .outputItems(VividMachines.ATOMIC_RECONSTRUCTOR.asStack())
                .EUt(GTValues.VA[GTValues.EV])
                .duration(20 * 90)
                .save(provider);

        var type = VividRecipeTypes.MATTER_RESHAPING_RECIPES;

        type.recipeBuilder("vividtech_matter_reshaping_platinum_group")
                .circuitMeta(11)
                .inputItems(TagPrefix.dust, GTMaterials.Platinum, 4)
                .inputItems(TagPrefix.dust, GTMaterials.Iron, 2)
                .inputFluids(GTMaterials.Hydrogen.getFluid(8000))
                .outputItems(TagPrefix.dust, GTMaterials.Osmium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Iridium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Ruthenium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Rhodium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Palladium, 3)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_rutile")
                .inputItems(TagPrefix.dust, GTMaterials.Rutile, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Titanium, 1)
                .outputFluids(GTMaterials.Oxygen.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Zircon shares the same input for zirconium and hafnium, so keep the
        // two outputs on different non-zero circuits.
        type.recipeBuilder("vividtech_matter_reshaping_zirconium")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTLMaterials.Zircon, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Zirconium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_hafnium")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTLMaterials.Zircon, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Hafnium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_germanium")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Ash, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Germanium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Without a circuit this recipe also matches the circuit-1 radium recipe
        // (both take uraninite dust), so pin it to circuit 2.
        type.recipeBuilder("vividtech_matter_reshaping_uraninite")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Uraninite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Uranium238, 1)
                .outputFluids(GTMaterials.Oxygen.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 晶质铀也会无电路产出铀-238，这里用电路 1 区分镭。
        type.recipeBuilder("vividtech_matter_reshaping_radium")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Uraninite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Radium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_actinium")
                .inputItems(TagPrefix.dust, GTMaterials.Radium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Actinium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_copper76")
                .inputItems(TagPrefix.dust, GTMaterials.Copper, 1)
                .outputItems(TagPrefix.dust, GTLMaterials.Copper76, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Circuit 4 isolates this from the circuit-1/2/3 polonium/protactinium/neptunium recipes.
        type.recipeBuilder("vividtech_matter_reshaping_uranium_235")
                .circuitMeta(4)
                .inputItems(TagPrefix.dust, GTMaterials.Uranium238, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Uranium235, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polonium")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Uranium238, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Polonium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 铀粉已有 1 号电路产出钋，这里用 2、3 号电路区分 Pa / Np。
        type.recipeBuilder("vividtech_matter_reshaping_protactinium")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Uranium238, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Protactinium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_neptunium")
                .circuitMeta(3)
                .inputItems(TagPrefix.dust, GTMaterials.Uranium238, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Neptunium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_plutonium_241")
                .inputItems(TagPrefix.dust, GTMaterials.Plutonium239, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Plutonium241, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_bastnasite_lanthanum")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Bastnasite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Lanthanum, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_bastnasite_cerium")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Bastnasite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Cerium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_erbium")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Erbium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_lutetium")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Lutetium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_yttrium")
                .circuitMeta(3)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Yttrium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 独居石稀土族：保留 1=Er、2=Lu、3=Y，其余元素使用 4..14 号电路。
        type.recipeBuilder("vividtech_matter_reshaping_monazite_ytterbium")
                .circuitMeta(4)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Ytterbium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_thulium")
                .circuitMeta(5)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Thulium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_terbium")
                .circuitMeta(6)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Terbium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_dysprosium")
                .circuitMeta(7)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Dysprosium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_holmium")
                .circuitMeta(8)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Holmium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_lanthanum")
                .circuitMeta(9)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Lanthanum, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_cerium")
                .circuitMeta(10)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Cerium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_praseodymium")
                .circuitMeta(11)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Praseodymium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_neodymium")
                .circuitMeta(12)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Neodymium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_gadolinium")
                .circuitMeta(13)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Gadolinium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_scandium")
                .circuitMeta(14)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Scandium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monazite_promethium")
                .circuitMeta(15)
                .inputItems(TagPrefix.dust, GTMaterials.Monazite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Promethium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_potassium_iodide")
                .circuitMeta(6)
                .inputItems(TagPrefix.dust, GTMaterials.Potassium, 1)
                .inputItems(TagPrefix.dust, GTMaterials.Iodine, 1)
                .outputItems(TagPrefix.dust, GTMaterials.PotassiumIodide, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_paracetamol")
                .circuitMeta(8)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 16)
                .inputFluids(GTMaterials.Hydrogen.getFluid(9000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1000))
                .inputFluids(GTMaterials.Oxygen.getFluid(2000))
                .outputItems(TagPrefix.dust, GTMaterials.Paracetamol, 2)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_prussian_blue")
                .circuitMeta(7)
                .inputItems(TagPrefix.dust, GTMaterials.Iron, 7)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 18)
                .inputFluids(GTMaterials.Nitrogen.getFluid(9000))
                .outputItems(TagPrefix.dust, GTMaterials.PrussianBlue, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_dtpa")
                .circuitMeta(9)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 28)
                .inputFluids(GTMaterials.Hydrogen.getFluid(23000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(3000))
                .inputFluids(GTMaterials.Oxygen.getFluid(10000))
                .outputItems(TagPrefix.dust, GTMaterials.DiethylenetriaminepentaaceticAcid, 2)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_scheelite")
                .inputItems(TagPrefix.dust, GTMaterials.Scheelite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Calcium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Tungsten, 1)
                .outputFluids(GTMaterials.Oxygen.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_tungstate")
                .inputItems(TagPrefix.dust, GTMaterials.Tungstate, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Lithium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Tungsten, 1)
                .outputFluids(GTMaterials.Oxygen.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_sulfuric_acid")
                .circuitMeta(4)
                .inputItems(TagPrefix.dust, GTMaterials.Sulfur, 1)
                .inputFluids(GTMaterials.DistilledWater.getFluid(4000))
                .outputFluids(GTMaterials.SulfuricAcid.getFluid(1000))
                .outputFluids(GTMaterials.Hydrogen.getFluid(3000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_hydrochloric_acid")
                .inputFluids(GTMaterials.SaltWater.getFluid(1000))
                .outputFluids(GTMaterials.HydrochloricAcid.getFluid(1000))
                .outputItems(TagPrefix.dust, GTMaterials.SodiumHydroxide, 3)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_iron_iii_chloride")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Iron, 2)
                .inputFluids(GTMaterials.Chlorine.getFluid(3000))
                .outputFluids(GTMaterials.Iron3Chloride.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polyethylene")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 2)
                .inputFluids(GTMaterials.Hydrogen.getFluid(2000))
                .outputFluids(GTMaterials.Polyethylene.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_ptfe")
                .circuitMeta(10)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 2)
                .inputFluids(GTMaterials.Fluorine.getFluid(2000))
                .outputFluids(GTMaterials.Polytetrafluoroethylene.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_pvc")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 2)
                .inputFluids(GTMaterials.HydrochloricAcid.getFluid(1000))
                .inputFluids(GTMaterials.Hydrogen.getFluid(1000))
                .outputFluids(GTMaterials.PolyvinylChloride.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_nitric_acid")
                .circuitMeta(1)
                .inputFluids(GTMaterials.Hydrogen.getFluid(1000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1000))
                .inputFluids(GTMaterials.Oxygen.getFluid(3000))
                .outputFluids(GTMaterials.NitricAcid.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polycaprolactam")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 24)
                .inputFluids(GTMaterials.DistilledWater.getFluid(22000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(2000))
                .outputFluids(GTMaterials.Polycaprolactam.getFluid(4000))
                .outputFluids(GTMaterials.Oxygen.getFluid(9000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_pvb")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 16)
                .inputFluids(GTMaterials.DistilledWater.getFluid(14000))
                .outputFluids(GTMaterials.PolyvinylButyral.getFluid(2000))
                .outputFluids(GTMaterials.Oxygen.getFluid(4000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polybenzimidazole")
                .circuitMeta(5)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 20)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(2000))
                .outputFluids(GTMaterials.Polybenzimidazole.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_dimethylhydrazine")
                .circuitMeta(4)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 2)
                .inputFluids(GTMaterials.Hydrogen.getFluid(4000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1000))
                .outputFluids(GTMaterials.Dimethylhydrazine.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_monomethylhydrazine")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 1)
                .inputFluids(GTMaterials.Hydrogen.getFluid(3000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1000))
                .outputFluids(GTLMaterials.Monomethylhydrazine.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_hydrazine")
                .circuitMeta(3)
                .inputFluids(GTMaterials.Hydrogen.getFluid(2000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1000))
                .outputFluids(GTLMaterials.Hydrazine.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_nitroglycerin")
                .circuitMeta(3)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 6)
                .inputFluids(GTMaterials.DistilledWater.getFluid(18000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(3000))
                .outputFluids(GTMaterials.GlycerylTrinitrate.getFluid(2000))
                .outputFluids(GTMaterials.Hydrogen.getFluid(13000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_epoxy")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 42)
                .inputFluids(GTMaterials.HydrochloricAcid.getFluid(50000))
                .inputFluids(GTMaterials.Oxygen.getFluid(5000))
                .outputFluids(GTMaterials.Epoxy.getFluid(2000))
                .outputFluids(GTMaterials.Chlorine.getFluid(24000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_silicone_rubber")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 4)
                .inputItems(TagPrefix.dust, GTMaterials.Silicon, 2)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6000))
                .inputFluids(GTMaterials.Oxygen.getFluid(1000))
                .outputFluids(GTMaterials.SiliconeRubber.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_kerosene")
                .circuitMeta(3)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 12)
                .inputFluids(GTMaterials.Hydrogen.getFluid(12000))
                .outputFluids(GTLMaterials.Kerosene.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_nether_air")
                .inputFluids(GTMaterials.CarbonMonoxide.getFluid(156_000))
                .inputFluids(GTMaterials.HydrogenSulfide.getFluid(42_000))
                .inputFluids(GTMaterials.Helium.getFluid(9_000))
                .outputFluids(GTMaterials.NetherAir.getFluid(2_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_ender_air")
                .inputFluids(GTMaterials.NitrogenDioxide.getFluid(156_000))
                .inputFluids(GTMaterials.Deuterium.getFluid(42_000))
                .inputFluids(GTMaterials.Xenon.getFluid(9_000))
                .outputFluids(GTMaterials.EnderAir.getFluid(2_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_styrene_butadiene_rubber")
                .circuitMeta(6)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 20)
                .inputFluids(GTMaterials.Hydrogen.getFluid(13_000))
                .outputFluids(GTMaterials.StyreneButadieneRubber.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polychlorinated_biphenyl")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 12)
                .inputFluids(GTMaterials.HydrochloricAcid.getFluid(8_000))
                .outputFluids(GTMaterials.PolychlorinatedBiphenyl.getFluid(1_000))
                .outputFluids(GTMaterials.Chlorine.getFluid(3_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_polyphenylene_sulfide")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 6)
                .inputItems(TagPrefix.dust, GTMaterials.Sulfur, 1)
                .inputFluids(GTMaterials.Hydrogen.getFluid(2_000))
                .outputFluids(GTMaterials.PolyphenyleneSulfide.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 按现有塑料单步配方的元素配平：C20H12O3；整体翻倍避免半桶。
        type.recipeBuilder("vividtech_matter_reshaping_polyetheretherketone")
                .circuitMeta(15)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 40)
                .inputFluids(GTMaterials.Hydrogen.getFluid(12_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(3_000))
                .outputFluids(GTLMaterials.Polyetheretherketone.getFluid(2_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 按现有塑料单步配方的元素配平：C22H12N2O6。
        type.recipeBuilder("vividtech_matter_reshaping_polyimide")
                .circuitMeta(16)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 22)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(1_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(3_000))
                .outputFluids(GTLMaterials.Polyimide.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        for (PlantBallSource source : PLANT_BALL_SOURCES) {
            plantBallVariant(type, "vividtech_matter_reshaping_mutagen", source, 8, 0)
                    .inputItems(TagPrefix.dust, GTMaterials.Naquadria, 1)
                    .inputFluids(GTMaterials.DistilledWater.getFluid(1_000))
                    .outputFluids(GTMaterials.Mutagen.getFluid(1_000))
                    .save(provider);
        }

        type.recipeBuilder("vividtech_matter_reshaping_sterilized_growth_medium")
                .circuitMeta(5)
                .inputItems(TagPrefix.dust, GTMaterials.Meat, 8)
                .inputItems(TagPrefix.dust, GTMaterials.Salt, 4)
                .inputItems(TagPrefix.dust, GTMaterials.Calcium, 4)
                .inputFluids(GTMaterials.Mutagen.getFluid(4_000))
                .outputFluids(GTMaterials.SterileGrowthMedium.getFluid(4_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        for (PlantBallSource source : PLANT_BALL_SOURCES) {
            plantBallVariant(type, "vividtech_matter_reshaping_bacterial_sludge", source, 4, 1)
                    .inputFluids(GTMaterials.DistilledWater.getFluid(1_000))
                    .outputFluids(GTMaterials.BacterialSludge.getFluid(1_000))
                    .save(provider);
        }

        for (PlantBallSource source : PLANT_BALL_SOURCES) {
            plantBallVariant(type, "vividtech_matter_reshaping_bacteria", source, 4, 2)
                    .inputFluids(GTMaterials.DistilledWater.getFluid(1_000))
                    .outputFluids(GTMaterials.Bacteria.getFluid(1_000))
                    .save(provider);
        }

        for (PlantBallSource source : PLANT_BALL_SOURCES) {
            plantBallVariant(type, "vividtech_matter_reshaping_biomass", source, 4, 0)
                    .inputFluids(GTMaterials.Water.getFluid(1_000))
                    .outputFluids(GTMaterials.Biomass.getFluid(1_000))
                    .save(provider);
        }

        ItemStack algaeExtract = item("kubejs", "tcetieseaweedextract", 16);
        if (algaeExtract.isEmpty()) {
            GTCEu.LOGGER.warn("[VividTech] Missing kubejs:tcetieseaweedextract; skipping biohmediumsterilized recipe");
        } else {
            type.recipeBuilder("vividtech_matter_reshaping_biohmediumsterilized")
                    .circuitMeta(3)
                    .inputItems(TagPrefix.dust, GTMaterials.Meat, 2)
                    .inputItems(TagPrefix.dust, GTMaterials.Salt, 1)
                    .inputItems(TagPrefix.dust, GTMaterials.Calcium, 1)
                    .inputItems(GTItems.STEM_CELLS, 64)
                    .inputItems(algaeExtract)
                    .inputItems(TagPrefix.dust, GTMaterials.Tritanium, 1)
                    .inputFluids(GTMaterials.Mutagen.getFluid(1_000))
                    .outputFluids(GTLMaterials.BiohmediumSterilized.getFluid(1_000))
                    .EUt(GTValues.VA[GTValues.EV])
                    .duration(200)
                    .save(provider);
        }

        ItemStack seaweedExtract = item("kubejs", "tcetieseaweedextract");
        if (seaweedExtract.isEmpty()) {
            GTCEu.LOGGER.warn("[VividTech] Missing kubejs:tcetieseaweedextract; skipping seaweed recipes");
        } else {
            type.recipeBuilder("vividtech_matter_reshaping_seaweed_extract")
                    .inputFluids(GTLMaterials.SeaweedBroth.getFluid(1_000))
                    .outputItems(seaweedExtract)
                    .EUt(GTValues.VA[GTValues.EV])
                    .duration(200)
                    .save(provider);

            type.recipeBuilder("vividtech_matter_reshaping_seaweed_broth")
                    .inputItems(seaweedExtract)
                    .inputFluids(GTLMaterials.UnknownNutrientAgar.getFluid(1_000))
                    .inputFluids(GTMaterials.Methane.getFluid(1_000))
                    .inputItems(TagPrefix.dustTiny, GTLMaterials.Mithril, 1)
                    .inputItems(GTItems.ENERGIUM_DUST, 1)
                    .outputFluids(GTLMaterials.SeaweedBroth.getFluid(2_000))
                    .EUt(GTValues.VA[GTValues.EV])
                    .duration(200)
                    .save(provider);
        }

        // 邻苯二甲酸 C8H6O4：沿用单步配方的半元素配平。
        type.recipeBuilder("vividtech_matter_reshaping_phthalic_acid")
                .circuitMeta(17)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 8)
                .inputFluids(GTMaterials.Hydrogen.getFluid(3_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(2_000))
                .outputFluids(GTMaterials.PhthalicAcid.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 乙醇 C2H6O：整体翻倍避免半桶，2B 乙醇。
        type.recipeBuilder("vividtech_matter_reshaping_ethanol")
                .circuitMeta(18)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 4)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(1_000))
                .outputFluids(GTMaterials.Ethanol.getFluid(2_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_absolute_ethanol")
                .circuitMeta(19)
                .inputFluids(GTMaterials.Ethanol.getFluid(1_000))
                .outputFluids(GTLMaterials.AbsoluteEthanol.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_netherite_scrap")
                .circuitMeta(20)
                .inputItems(Items.ANCIENT_DEBRIS, 1)
                .inputFluids(GTMaterials.NetherAir.getFluid(1_000))
                .outputItems(new ItemStack(Items.NETHERITE_SCRAP, 4))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // 1 下界合金碎片 → 1 粗下界合金粉，普通磨粉电压。
        GTRecipeTypes.MACERATOR_RECIPES.recipeBuilder("vividtech_macerate_netherite_scrap")
                .inputItems(new ItemStack(Items.NETHERITE_SCRAP, 1))
                .outputItems(TagPrefix.dust, GTLMaterials.RawNetherite, 1)
                .EUt(2)
                .duration(150)
                .save(provider);

        // 1 粗下界合金粉 + 1 注魔金粉 + 100 mB 下界空气 → 144 mB 液态下界合金。
        // 10400 K 需要三钛线圈；气态氩作为保护气缩短时长。
        GCyMRecipeTypes.ALLOY_BLAST_RECIPES.recipeBuilder("vividtech_netherite_from_raw_dust")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTLMaterials.RawNetherite, 1)
                .inputItems(TagPrefix.dust, GTLMaterials.InfusedGold, 1)
                .inputFluids(GTMaterials.NetherAir.getFluid(100))
                .outputFluids(GTLMaterials.Netherite.getFluid(144))
                .EUt(GTValues.VA[GTValues.ZPM])
                .duration(800)
                .blastFurnaceTemp(10_400)
                .save(provider);

        GCyMRecipeTypes.ALLOY_BLAST_RECIPES.recipeBuilder("vividtech_netherite_from_raw_dust_argon")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTLMaterials.RawNetherite, 1)
                .inputItems(TagPrefix.dust, GTLMaterials.InfusedGold, 1)
                .inputFluids(GTMaterials.NetherAir.getFluid(100))
                .inputFluids(GTMaterials.Argon.getFluid(50))
                .outputFluids(GTLMaterials.Netherite.getFluid(144))
                .EUt(GTValues.VA[GTValues.ZPM])
                .duration(536)
                .blastFurnaceTemp(10_400)
                .save(provider);

        // 磁化：输入使用精确的 GT 形态，避免与 KubeJS 的旧磁化杆配方竞争。
        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_ingot")
                .inputItems(TagPrefix.ingot, GTLMaterials.Netherite, 1)
                .outputItems(TagPrefix.ingot, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(200)
                .save(provider);

        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_plate")
                .inputItems(TagPrefix.plate, GTLMaterials.Netherite, 1)
                .outputItems(TagPrefix.plate, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(200)
                .save(provider);

        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_rod")
                .inputItems(ChemicalHelper.get(TagPrefix.rod, GTLMaterials.Netherite))
                .outputItems(TagPrefix.rod, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(200)
                .save(provider);

        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_long_rod")
                .inputItems(ChemicalHelper.get(TagPrefix.rodLong, GTLMaterials.Netherite))
                .outputItems(TagPrefix.rodLong, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(400)
                .save(provider);

        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_bolt")
                .inputItems(TagPrefix.bolt, GTLMaterials.Netherite, 1)
                .outputItems(TagPrefix.bolt, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(100)
                .save(provider);

        GTRecipeTypes.POLARIZER_RECIPES.recipeBuilder("vividtech_polarize_netherite_screw")
                .inputItems(TagPrefix.screw, GTLMaterials.Netherite, 1)
                .outputItems(TagPrefix.screw, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(GTValues.VA[GTValues.UHV])
                .duration(100)
                .save(provider);

        // Exact-GT-item replacements for the two removed tag-based auto recipes.
        GTRecipeTypes.FORGE_HAMMER_RECIPES.recipeBuilder("vividtech_netherite_long_rod_from_rods")
                .inputItems(ChemicalHelper.get(TagPrefix.rod, GTLMaterials.Netherite), 2)
                .outputItems(TagPrefix.rodLong, GTLMaterials.Netherite, 1)
                .EUt(30)
                .duration(200)
                .save(provider);

        GTRecipeTypes.FORGE_HAMMER_RECIPES.recipeBuilder("vividtech_magnetized_netherite_long_rod_from_rods")
                .inputItems(ChemicalHelper.get(TagPrefix.rod, GTLMaterials.MagnetizedNetherite), 2)
                .outputItems(TagPrefix.rodLong, GTLMaterials.MagnetizedNetherite, 1)
                .EUt(30)
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_samarium")
                .inputItems(TagPrefix.dust, GTLMaterials.SamariumRefinedPowder, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Samarium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_trinium")
                .circuitMeta(2)
                .inputItems(TagPrefix.dust, GTMaterials.NaquadahEnriched, 16)
                .outputItems(TagPrefix.dust, GTMaterials.Trinium, 2)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_fluoroantimonic_acid")
                .circuitMeta(7)
                .inputItems(TagPrefix.dust, GTMaterials.Antimony, 2)
                .inputFluids(GTMaterials.Hydrogen.getFluid(2000))
                .inputFluids(GTMaterials.Fluorine.getFluid(7000))
                .outputFluids(GTMaterials.FluoroantimonicAcid.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_radon_naquadria_octafluoride")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.NaquadahEnriched, 6)
                .inputFluids(GTMaterials.FluoroantimonicAcid.getFluid(1000))
                .inputFluids(GTMaterials.Fluorine.getFluid(32000))
                .inputFluids(GTMaterials.Radon.getFluid(4000))
                .outputFluids(GTLMaterials.RadonNaquadriaOctafluoride.getFluid(4000))
                .outputFluids(GTMaterials.NaquadriaSolution.getFluid(4000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_acidic_naquadria_caesiumfluoride")
                .inputFluids(GTLMaterials.RadonNaquadriaOctafluoride.getFluid(2000))
                .inputItems(TagPrefix.dust, GTMaterials.Caesium, 2)
                .inputFluids(GTMaterials.SulfuricAcid.getFluid(4000))
                .outputFluids(GTLMaterials.AcidicNaquadriaCaesiumfluoride.getFluid(6000))
                .outputFluids(GTMaterials.Hydrogen.getFluid(8000))
                .outputFluids(GTMaterials.Fluorine.getFluid(5000))
                .outputFluids(GTMaterials.Radon.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_naquadria")
                .circuitMeta(12)
                .inputItems(TagPrefix.dust, GTMaterials.NaquadriaSulfate, 1)
                .inputFluids(GTMaterials.Hydrogen.getFluid(2000))
                .outputItems(TagPrefix.dust, GTMaterials.Naquadria, 1)
                .outputFluids(GTMaterials.SulfuricAcid.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Meat alone is also present in the sterilized growth medium / biohmedium
        // recipes, so without a circuit this recipe can steal those patterns.
        type.recipeBuilder("vividtech_matter_reshaping_agar")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Meat, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Agar, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Zr2 Fe8 Bi24 Si30 Te36 + O32B -> 64 Magneto Resonatic dust.
        // No other matter-reshaping recipe uses this combination of inputs, so no circuit is needed.
        type.recipeBuilder("vividtech_matter_reshaping_magneto_resonatic")
                .circuitMeta(3)
                .inputItems(TagPrefix.dust, GTMaterials.Zirconium, 2)
                .inputItems(TagPrefix.dust, GTMaterials.Iron, 8)
                .inputItems(TagPrefix.dust, GTMaterials.Bismuth, 24)
                .inputItems(TagPrefix.dust, GTMaterials.Silicon, 30)
                .inputItems(TagPrefix.dust, GTMaterials.Tellurium, 36)
                .inputItems(TagPrefix.plateDouble, GTLMaterials.FluxedElectrum, 8)
                .inputFluids(GTMaterials.Oxygen.getFluid(32_000))
                .outputItems(TagPrefix.dust, GTLMaterials.MagnetoResonatic, 64)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Molybdenite is unique to this recipe in the matter-reshaping type, so no circuit is needed.
        type.recipeBuilder("vividtech_matter_reshaping_rhenium")
                .inputItems(TagPrefix.dust, GTMaterials.Molybdenite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Rhenium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // [8]cycloparaphenylene, C48H32, one ring per 1000 mB.
        type.recipeBuilder("vividtech_matter_reshaping_cycloparaphenylene")
                .circuitMeta(20)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 48)
                .inputFluids(GTMaterials.Hydrogen.getFluid(32_000))
                .outputFluids(GTLMaterials.Cycloparaphenylene.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // C60H12N12: keep the fullerene C60 cage and add 12 H + 12 N.
        type.recipeBuilder("vividtech_matter_reshaping_azafullerene")
                .circuitMeta(19)
                .inputItems(TagPrefix.dust, GTLMaterials.Fullerene, 1)
                .inputFluids(GTMaterials.Hydrogen.getFluid(12_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(12_000))
                .outputFluids(GTLMaterials.Azafullerene.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // CL-20 / HNIW: C6H6N12O12, one formula unit per dust.
        type.recipeBuilder("vividtech_matter_reshaping_hexanitrohexaaxaisowurtzitane")
                .circuitMeta(21)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 6)
                .inputFluids(GTMaterials.Hydrogen.getFluid(6_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(12_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(12_000))
                .outputItems(TagPrefix.dust, GTLMaterials.Hexanitrohexaaxaisowurtzitane, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Hexamethylenetetramine, C6H12N4.
        type.recipeBuilder("vividtech_matter_reshaping_hexamethylenetetramine")
                .circuitMeta(13)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 6)
                .inputFluids(GTMaterials.Hydrogen.getFluid(12_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(4_000))
                .outputItems(TagPrefix.dust, GTLMaterials.Hexamethylenetetramine, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Nitric acid -> fuming nitric acid; its own circuit keeps future recipes from stealing it.
        type.recipeBuilder("vividtech_matter_reshaping_fuming_nitric_acid")
                .circuitMeta(22)
                .inputFluids(GTMaterials.NitricAcid.getFluid(1_000))
                .outputFluids(GTLMaterials.FumingNitricAcid.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Both reactions take the same Actinium dust, so keep them on distinct circuits.
        type.recipeBuilder("vividtech_matter_reshaping_francium")
                .circuitMeta(21)
                .inputItems(TagPrefix.dust, GTMaterials.Actinium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Francium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_rutherfordium")
                .circuitMeta(22)
                .inputItems(TagPrefix.dust, GTMaterials.Actinium, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Rutherfordium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // Vanilla water shortcut for the 16 purified-water grades. Fluid matching is
        // "at least this much", so every grade needs its own circuit to avoid the 1B
        // recipe swallowing higher-grade inputs.
        Material[] purifiedWater = {
                GTLMaterials.GradePurifiedWater1, GTLMaterials.GradePurifiedWater2,
                GTLMaterials.GradePurifiedWater3, GTLMaterials.GradePurifiedWater4,
                GTLMaterials.GradePurifiedWater5, GTLMaterials.GradePurifiedWater6,
                GTLMaterials.GradePurifiedWater7, GTLMaterials.GradePurifiedWater8,
                GTLMaterials.GradePurifiedWater9, GTLMaterials.GradePurifiedWater10,
                GTLMaterials.GradePurifiedWater11, GTLMaterials.GradePurifiedWater12,
                GTLMaterials.GradePurifiedWater13, GTLMaterials.GradePurifiedWater14,
                GTLMaterials.GradePurifiedWater15, GTLMaterials.GradePurifiedWater16
        };
        for (int grade = 1; grade <= purifiedWater.length; grade++) {
            type.recipeBuilder("vividtech_matter_reshaping_grade_" + grade + "_purified_water")
                    .circuitMeta(grade)
                    .inputFluids(GTMaterials.Water.getFluid(grade * 1000))
                    .outputFluids(purifiedWater[grade - 1].getFluid(1000))
                    .EUt(GTValues.VA[GTValues.EV])
                    .duration(200)
                    .save(provider);
        }

        type.recipeBuilder("vividtech_matter_reshaping_photoresist")
                .circuitMeta(23)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 13)
                .inputItems(TagPrefix.dust, GTMaterials.Titanium, 1)
                .inputFluids(GTMaterials.HydrochloricAcid.getFluid(4000))
                .inputFluids(GTMaterials.DistilledWater.getFluid(6000))
                .outputFluids(GTMaterials.Oxygen.getFluid(2000))
                .outputFluids(GTLMaterials.Photoresist.getFluid(1000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_fullerene")
                .circuitMeta(24)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 60)
                .outputItems(TagPrefix.dust, GTLMaterials.Fullerene, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // C14H10N2O2: one PPTA repeat unit, 1000 mB liquid crystal kevlar.
        type.recipeBuilder("vividtech_matter_reshaping_liquid_crystal_kevlar")
                .circuitMeta(25)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 14)
                .inputFluids(GTMaterials.Hydrogen.getFluid(10_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(2_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(2_000))
                .outputFluids(GTLMaterials.LiquidCrystalKevlar.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        // C88H86N10O22 (one recipe-scale polyurethane resin oligomer), 1000 mB.
        type.recipeBuilder("vividtech_matter_reshaping_polyurethane_resin")
                .circuitMeta(26)
                .inputItems(TagPrefix.dust, GTMaterials.Carbon, 88)
                .inputFluids(GTMaterials.Hydrogen.getFluid(86_000))
                .inputFluids(GTMaterials.Nitrogen.getFluid(10_000))
                .inputFluids(GTMaterials.Oxygen.getFluid(22_000))
                .outputFluids(GTLMaterials.PolyurethaneResin.getFluid(1_000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_trinium_compound")
                .inputItems(TagPrefix.dust, GTLMaterials.CompoundTriniite, 1)
                .outputItems(TagPrefix.dust, GTMaterials.Trinium, 1)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);

        type.recipeBuilder("vividtech_matter_reshaping_iridium_trichloride_solution")
                .inputItems(TagPrefix.dust, GTMaterials.Iridium, 2)
                .inputFluids(GTMaterials.Chlorine.getFluid(3000))
                .outputFluids(GTLMaterials.IridiumTrichlorideSolution.getFluid(2000))
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200)
                .save(provider);
    }

    private static void addPrimitiveMagicEnergyRecipes(Consumer<FinishedRecipe> provider) {
        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_lv",
                GTLMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.LV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_LV,
                'B', Blocks.EMERALD_BLOCK,
                'C', GTItems.SENSOR_LV,
                'D', Items.ENDER_PEARL,
                'E', GTMachines.HULL[GTValues.LV].asStack(),
                'F', Blocks.DIAMOND_BLOCK);

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_mv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.MV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_MV,
                'B', Blocks.AMETHYST_CLUSTER,
                'C', GTItems.SENSOR_MV,
                'D', GTItems.FIELD_GENERATOR_LV,
                'E', GTMachines.HULL[GTValues.MV].asStack(),
                'F', GTLMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.LV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_hv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.HV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_HV,
                'B', Items.END_CRYSTAL,
                'C', GTItems.SENSOR_HV,
                'D', GTItems.FIELD_GENERATOR_MV,
                'E', GTMachines.HULL[GTValues.HV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.MV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_ev",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.EV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_EV,
                'B', Items.HEART_OF_THE_SEA,
                'C', GTItems.SENSOR_EV,
                'D', GTItems.FIELD_GENERATOR_HV,
                'E', GTMachines.HULL[GTValues.EV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.HV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_iv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.IV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_IV,
                'B', Items.NETHER_STAR,
                'C', GTItems.SENSOR_IV,
                'D', GTItems.FIELD_GENERATOR_EV,
                'E', GTMachines.HULL[GTValues.IV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.EV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_luv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.LuV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_LuV,
                'B', Blocks.NETHERITE_BLOCK,
                'C', GTItems.SENSOR_LuV,
                'D', GTItems.FIELD_GENERATOR_IV,
                'E', GTMachines.HULL[GTValues.LuV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.IV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_zpm",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.ZPM].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_ZPM,
                'B', ChemicalHelper.getBlock(TagPrefix.block, GTMaterials.Naquadria),
                'C', GTItems.SENSOR_ZPM,
                'D', GTItems.FIELD_GENERATOR_LuV,
                'E', GTMachines.HULL[GTValues.ZPM].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.LuV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_uv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_UV,
                'B', ChemicalHelper.getBlock(TagPrefix.block, GTLMaterials.Mithril),
                'C', GTItems.SENSOR_UV,
                'D', GTItems.FIELD_GENERATOR_ZPM,
                'E', GTMachines.HULL[GTValues.UV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.ZPM].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_uhv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UHV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_UHV,
                'B', ChemicalHelper.getBlock(TagPrefix.block, GTLMaterials.Quantanium),
                'C', GTItems.SENSOR_UHV,
                'D', GTItems.FIELD_GENERATOR_UV,
                'E', GTMachines.HULL[GTValues.UHV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_uev",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UEV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_UEV,
                'B', ChemicalHelper.getBlock(TagPrefix.block, GTLMaterials.Adamantium),
                'C', GTItems.SENSOR_UEV,
                'D', GTItems.FIELD_GENERATOR_UHV,
                'E', GTMachines.HULL[GTValues.UEV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UHV].asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "primitive_magic_energy_uiv",
                VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UIV].asStack(),
                "ABC", "DED", "CFA",
                'A', GTItems.EMITTER_UIV,
                'B', ChemicalHelper.getBlock(TagPrefix.block, GTLMaterials.HeavyQuarkDegenerateMatter),
                'C', GTItems.SENSOR_UIV,
                'D', GTItems.FIELD_GENERATOR_UEV,
                'E', GTMachines.HULL[GTValues.UIV].asStack(),
                'F', VividMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.UEV].asStack());
    }

    private static void addCompressedMagicEnergyRecipes(Consumer<FinishedRecipe> provider) {
        int[] tiers = { GTValues.LV, GTValues.MV, GTValues.HV, GTValues.EV, GTValues.IV, GTValues.LuV,
                GTValues.ZPM, GTValues.UV, GTValues.UHV, GTValues.UEV, GTValues.UIV };
        for (int tier : tiers) {
            MachineDefinition input = tier == GTValues.LV ?
                    GTLMachines.PRIMITIVE_MAGIC_ENERGY[GTValues.LV] :
                    VividMachines.PRIMITIVE_MAGIC_ENERGY[tier];
            GTRecipeTypes.COMPRESSOR_RECIPES.recipeBuilder(
                            "compressed_primitive_magic_energy_" + GTValues.VN[tier].toLowerCase(Locale.ROOT))
                    .inputItems(input, 16)
                    .outputItems(VividMachines.COMPRESSED_PRIMITIVE_MAGIC_ENERGY[tier].asStack())
                    .EUt(30).duration(20 * 60)
                    .save(provider);
        }
    }

    private static void addSteamModuleRecipes(Consumer<FinishedRecipe> provider) {
        Map<String, MachineDefinition> workBlocks = new LinkedHashMap<>();
        workBlocks.put("circuit_assembly", MultiBlockMachineA.LARGE_STEAM_CIRCUIT_ASSEMBLER);
        workBlocks.put("forge_hammer", MultiBlockMachineA.STEAM_PISTON_HAMMER);
        workBlocks.put("compressor", MultiBlockMachineA.STEAM_PRESSOR);
        workBlocks.put("macerator", GTMachines.STEAM_GRINDER);
        workBlocks.put("alloy_smelter", MultiBlockMachineA.STEAM_FOUNDRY);
        workBlocks.put("mixer", MultiBlockMachineA.STEAM_MIXER);
        workBlocks.put("centrifuge", MultiBlockMachineA.LARGE_STEAM_CENTRIFUGE);
        workBlocks.put("thermal_centrifuge", MultiBlockMachineA.LARGE_STEAM_THERMAL_CENTRIFUGE);
        workBlocks.put("ore_washer", MultiBlockMachineA.LARGE_STEAM_ORE_WASHER);
        workBlocks.put("chemical_bath", MultiBlockMachineA.STEAM_BATH);
        workBlocks.put("extractor", GTMachines.STEAM_EXTRACTOR.first());
        workBlocks.put("furnace", GTMachines.STEAM_OVEN);
        workBlocks.put("rock_breaker", GTMachines.STEAM_ROCK_CRUSHER.first());
        workBlocks.put("arc_furnace", GTMachines.ARC_FURNACE[GTValues.LV]);
        workBlocks.put("assembler", GTMachines.ASSEMBLER[GTValues.LV]);
        workBlocks.put("autoclave", GTMachines.AUTOCLAVE[GTValues.LV]);
        workBlocks.put("bender", GTMachines.BENDER[GTValues.LV]);
        workBlocks.put("brewery", GTMachines.BREWERY[GTValues.LV]);
        workBlocks.put("canner", GTMachines.CANNER[GTValues.LV]);
        workBlocks.put("chemical_reactor", GTMachines.CHEMICAL_REACTOR[GTValues.LV]);
        workBlocks.put("cutter", GTMachines.CUTTER[GTValues.LV]);
        workBlocks.put("distillery", GTMachines.DISTILLERY[GTValues.LV]);
        workBlocks.put("electrolyzer", GTMachines.ELECTROLYZER[GTValues.LV]);
        workBlocks.put("extruder", GTMachines.EXTRUDER[GTValues.LV]);
        workBlocks.put("fermenter", GTMachines.FERMENTER[GTValues.LV]);
        workBlocks.put("fluid_heater", GTMachines.FLUID_HEATER[GTValues.LV]);
        workBlocks.put("fluid_solidifier", GTMachines.FLUID_SOLIDIFIER[GTValues.LV]);
        workBlocks.put("forming_press", GTMachines.FORMING_PRESS[GTValues.LV]);
        workBlocks.put("lathe", GTMachines.LATHE[GTValues.LV]);
        workBlocks.put("polarizer", GTMachines.POLARIZER[GTValues.LV]);
        workBlocks.put("laser_engraver", GTMachines.LASER_ENGRAVER[GTValues.LV]);
        workBlocks.put("sifter", GTMachines.SIFTER[GTValues.LV]);
        workBlocks.put("wiremill", GTMachines.WIREMILL[GTValues.LV]);
        workBlocks.put("gas_collector", GTMachines.GAS_COLLECTOR[GTValues.LV]);
        workBlocks.put("packer", GTMachines.PACKER[GTValues.LV]);
        workBlocks.put("dehydrator", GTLMachines.DEHYDRATOR[GTValues.LV]);
        workBlocks.put("lightning_processor", GTLMachines.LIGHTNING_PROCESSOR[GTValues.LV]);

        for (Map.Entry<String, MachineDefinition> entry : workBlocks.entrySet()) {
            String type = entry.getKey();
            MachineDefinition workBlock = entry.getValue();

            GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_" + type + "_mk1")
                    .inputItems(workBlock, 4)
                    .inputItems(TagPrefix.frameGt, GTMaterials.TreatedWood, 4)
                    .inputItems(TagPrefix.screw, GTMaterials.WroughtIron, 8)
                    .inputItems(TagPrefix.plate, GTMaterials.WroughtIron, 32)
                    .inputItems(GTItems.EMITTER_LV, 8)
                    .inputItems(CustomTags.LV_CIRCUITS, 8)
                    .outputItems(VividMachines.getSteamModule(type, 1).asStack())
                    .EUt(30).duration(20 * 60)
                    .save(provider);

            GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_" + type + "_mk2")
                    .inputItems(VividMachines.getSteamModule(type, 1), 1)
                    .inputItems(TagPrefix.frameGt, GTMaterials.Bronze, 4)
                    .inputItems(TagPrefix.screw, GTMaterials.Aluminium, 8)
                    .inputItems(TagPrefix.plateDouble, GTMaterials.Aluminium, 16)
                    .inputItems(GTItems.EMITTER_MV, 8)
                    .inputItems(CustomTags.MV_CIRCUITS, 8)
                    .outputItems(VividMachines.getSteamModule(type, 2).asStack())
                    .EUt(120).duration(20 * 60)
                    .save(provider);

            GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_" + type + "_mk3")
                    .inputItems(VividMachines.getSteamModule(type, 2), 1)
                    .inputItems(TagPrefix.frameGt, GTMaterials.Aluminium, 4)
                    .inputItems(TagPrefix.screw, GTMaterials.StainlessSteel, 8)
                    .inputItems(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 16)
                    .inputItems(GTItems.EMITTER_HV, 8)
                    .inputItems(CustomTags.HV_CIRCUITS, 8)
                    .outputItems(VividMachines.getSteamModule(type, 3).asStack())
                    .EUt(480).duration(20 * 60)
                    .save(provider);
        }

        addResourceModuleRecipes(provider);
    }

    private static void addResourceModuleRecipes(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_stratum_mining_mk1")
                .inputItems(GTMachines.STEAM_MINER, 4)
                .inputItems(TagPrefix.frameGt, GTMaterials.TreatedWood, 4)
                .inputItems(TagPrefix.screw, GTMaterials.WroughtIron, 8)
                .inputItems(TagPrefix.plate, GTMaterials.WroughtIron, 32)
                .inputItems(GTItems.EMITTER_LV, 8)
                .inputItems(GTItems.ELECTRIC_MOTOR_LV, 8)
                .inputItems(CustomTags.LV_CIRCUITS, 8)
                .outputItems(VividMachines.getSteamModule("stratum_mining", 1).asStack())
                .EUt(30).duration(20 * 60)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_stratum_drilling_mk1")
                .inputItems(GTMachines.STEAM_MINER, 4)
                .inputItems(TagPrefix.frameGt, GTMaterials.TreatedWood, 4)
                .inputItems(TagPrefix.screw, GTMaterials.WroughtIron, 8)
                .inputItems(TagPrefix.plate, GTMaterials.WroughtIron, 32)
                .inputItems(GTItems.EMITTER_LV, 8)
                .inputItems(TagPrefix.toolHeadDrill, GTMaterials.Iron, 8)
                .inputItems(CustomTags.LV_CIRCUITS, 8)
                .outputItems(VividMachines.getSteamModule("stratum_drilling", 1).asStack())
                .EUt(30).duration(20 * 60)
                .save(provider);

        addResourceModuleUpgradeRecipes(provider, "stratum_mining");
        addResourceModuleUpgradeRecipes(provider, "stratum_drilling");
    }

    private static void addResourceModuleUpgradeRecipes(Consumer<FinishedRecipe> provider, String type) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_" + type + "_mk2")
                .inputItems(VividMachines.getSteamModule(type, 1), 1)
                .inputItems(TagPrefix.frameGt, GTMaterials.Bronze, 4)
                .inputItems(TagPrefix.screw, GTMaterials.Aluminium, 8)
                .inputItems(TagPrefix.plateDouble, GTMaterials.Aluminium, 16)
                .inputItems(GTItems.EMITTER_MV, 8)
                .inputItems(CustomTags.MV_CIRCUITS, 8)
                .outputItems(VividMachines.getSteamModule(type, 2).asStack())
                .EUt(120).duration(20 * 60)
                .save(provider);

        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("steam_module_" + type + "_mk3")
                .inputItems(VividMachines.getSteamModule(type, 2), 1)
                .inputItems(TagPrefix.frameGt, GTMaterials.Aluminium, 4)
                .inputItems(TagPrefix.screw, GTMaterials.StainlessSteel, 8)
                .inputItems(TagPrefix.plateDouble, GTMaterials.StainlessSteel, 16)
                .inputItems(GTItems.EMITTER_HV, 8)
                .inputItems(CustomTags.HV_CIRCUITS, 8)
                .outputItems(VividMachines.getSteamModule(type, 3).asStack())
                .EUt(480).duration(20 * 60)
                .save(provider);
    }

    /**
     * 为所有还没有高压釜结晶配方的宝石粉补充水/蒸馏水结晶配方。
     * 水：70% 概率产出，60 秒；蒸馏水：必定产出，30 秒。
     */
    private static void addAutoclaveRecipes(Consumer<FinishedRecipe> provider) {
        for (Material material : GTCEuAPI.materialManager.getRegisteredMaterials()) {
            if (!material.hasProperty(PropertyKey.GEM) || !material.hasProperty(PropertyKey.DUST)) {
                continue;
            }
            // GT/GTLCore 会为 CRYSTALLIZABLE 材料生成同款高压釜配方。
            if (material.hasFlag(MaterialFlags.CRYSTALLIZABLE)) {
                continue;
            }
            // 兰波顿有独立的 15 粉 + 1000 mB 结晶配方，避免加入更廉价的替代路线。
            if (material == GTMaterials.Lapotron) {
                continue;
            }
            addAutoclaveRecipe(provider, material);
        }
    }

    private static void addAutoclaveRecipe(Consumer<FinishedRecipe> provider, Material material) {
        ItemStack dust = ChemicalHelper.get(TagPrefix.dust, material);
        ItemStack product = ChemicalHelper.get(TagPrefix.gem, material);
        if (dust.isEmpty() || product.isEmpty()) {
            return;
        }
        String id = material.getResourceLocation().toString().replace(':', '_');

        GTRecipeTypes.AUTOCLAVE_RECIPES.recipeBuilder("vividtech_autoclave_" + id + "_water")
                .inputItems(dust.copy())
                .inputFluids(GTMaterials.Water.getFluid(250))
                .chancedOutput(product.copy(), 7000, 0)
                .EUt(24)
                .duration(20 * 60)
                .save(provider);

        GTRecipeTypes.AUTOCLAVE_RECIPES.recipeBuilder("vividtech_autoclave_" + id + "_distilled_water")
                .inputItems(dust.copy())
                .inputFluids(GTMaterials.DistilledWater.getFluid(50))
                .outputItems(product.copy())
                .EUt(24)
                .duration(20 * 30)
                .save(provider);
    }

    private static void addCrystalAggregationRecipes(Consumer<FinishedRecipe> provider) {
        addCrystalAggregationFactoryRecipe(provider);
        addCrystalBouleRecipes(provider);
        addGemAggregationRecipes(provider);
    }

    private static void addCrystalAggregationFactoryRecipe(Consumer<FinishedRecipe> provider) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("crystal_aggregation_factory")
                .inputItems(GTBlocks.CASING_ALUMINIUM_FROSTPROOF.asStack(4))
                .inputItems(TagPrefix.frameGt, GTMaterials.Aluminium, 4)
                .inputItems(GTItems.EMITTER_MV, 8)
                .inputItems(GTItems.SENSOR_MV, 8)
                .inputItems(GTItems.FIELD_GENERATOR_MV, 6)
                .inputItems(CustomTags.MV_CIRCUITS, 12)
                .inputFluids(GTMaterials.VanadiumSteel.getFluid(1296))
                .outputItems(VividMachines.CRYSTAL_AGGREGATION_FACTORY.asStack())
                .EUt(GTValues.VA[GTValues.MV])
                .duration(20 * 60)
                .save(provider);
    }

    private static void addCrystalBouleRecipes(Consumer<FinishedRecipe> provider) {
        var type = VividRecipeTypes.CRYSTAL_AGGREGATION_RECIPES;

        type.recipeBuilder("vividtech_crystal_silicon_boule")
                .circuitMeta(1)
                .inputItems(TagPrefix.dust, GTMaterials.Silicon, 32)
                .inputItems(TagPrefix.dustSmall, GTMaterials.GalliumArsenide, 1)
                .outputItems(GTItems.SILICON_BOULE.asStack())
                .blastFurnaceTemp(1784)
                .duration(900).EUt(GTValues.VA[GTValues.MV])
                .addData("vividtech_crystal_boule", true)
                .save(provider);

        type.recipeBuilder("vividtech_crystal_phosphorus_boule")
                .inputItems(TagPrefix.dust, GTMaterials.Silicon, 64)
                .inputItems(TagPrefix.dust, GTMaterials.Phosphorus, 8)
                .inputItems(TagPrefix.dustSmall, GTMaterials.GalliumArsenide, 2)
                .inputFluids(GTMaterials.Nitrogen.getFluid(8000))
                .outputItems(GTItems.PHOSPHORUS_BOULE.asStack())
                .blastFurnaceTemp(2484)
                .duration(1200).EUt(GTValues.VA[GTValues.HV])
                .addData("vividtech_crystal_boule", true)
                .save(provider);

        type.recipeBuilder("vividtech_crystal_naquadah_boule")
                .inputItems(TagPrefix.block, GTMaterials.Silicon, 16)
                .inputItems(TagPrefix.ingot, GTMaterials.Naquadah, 1)
                .inputItems(TagPrefix.dust, GTMaterials.GalliumArsenide, 1)
                .inputFluids(GTMaterials.Argon.getFluid(8000))
                .outputItems(GTItems.NAQUADAH_BOULE.asStack())
                .blastFurnaceTemp(5400)
                .duration(1500).EUt(GTValues.VA[GTValues.EV])
                .addData("vividtech_crystal_boule", true)
                .save(provider);

        type.recipeBuilder("vividtech_crystal_neutronium_boule")
                .inputItems(TagPrefix.block, GTMaterials.Silicon, 32)
                .inputItems(TagPrefix.ingot, GTMaterials.Neutronium, 4)
                .inputItems(TagPrefix.dust, GTMaterials.GalliumArsenide, 2)
                .inputFluids(GTMaterials.Xenon.getFluid(8000))
                .outputItems(GTItems.NEUTRONIUM_BOULE.asStack())
                .blastFurnaceTemp(6484)
                .duration(1800).EUt(GTValues.VA[GTValues.IV])
                .addData("vividtech_crystal_boule", true)
                .save(provider);

        ItemStack rutherfordiumBoule = item("kubejs", "rutherfordium_neutronium_boule");
        if (!rutherfordiumBoule.isEmpty()) {
            type.recipeBuilder("vividtech_crystal_rutherfordium_neutronium_boule")
                    .inputItems(GTItems.NEUTRONIUM_BOULE.asStack())
                    .inputItems(TagPrefix.dust, GTMaterials.Rutherfordium, 4)
                    .inputFluids(GTMaterials.Radon.getFluid(8000))
                    .outputItems(rutherfordiumBoule.copy())
                    .blastFurnaceTemp(8100)
                    .duration(2100).EUt(GTValues.VA[GTValues.LuV])
                    .addData("vividtech_crystal_boule", true)
                    .save(provider);
        }

        ItemStack taraniumBoule = item("kubejs", "taranium_boule");
        if (!taraniumBoule.isEmpty()) {
            type.recipeBuilder("vividtech_crystal_taranium_boule")
                    .inputItems(TagPrefix.block, GTMaterials.Silicon, 64)
                    .inputItems(TagPrefix.ingot, GTLMaterials.Taranium, 8)
                    .inputItems(TagPrefix.dust, GTMaterials.GalliumArsenide, 4)
                    .inputFluids(GTMaterials.Radon.getFluid(16000))
                    .outputItems(taraniumBoule.copy())
                    .blastFurnaceTemp(10500)
                    .duration(2400).EUt(GTValues.VA[GTValues.ZPM])
                    .addData("vividtech_crystal_boule", true)
                    .save(provider);
        }

    }

    private static void addGemAggregationRecipes(Consumer<FinishedRecipe> provider) {
        for (Material material : GTCEuAPI.materialManager.getRegisteredMaterials()) {
            if (!material.hasProperty(PropertyKey.GEM)) {
                continue;
            }
            ItemStack dust = ChemicalHelper.get(TagPrefix.dust, material);
            if (dust.isEmpty() && material == GTLMaterials.MagnetoResonatic) {
                dust = item("gtceu", "magneto_resonatic_dust");
            }
            if (dust.isEmpty()) {
                continue;
            }
            String id = material.getResourceLocation().toString().replace(':', '_').replace('/', '_');
            addGemAggregationRecipe(provider, id, dust, ChemicalHelper.get(TagPrefix.gem, material),
                    1, 1, 100, 600);
            addGemAggregationRecipe(provider, id, dust, ChemicalHelper.get(TagPrefix.gemFlawless, material),
                    2, 2, 500, 1200);
            addGemAggregationRecipe(provider, id, dust, ChemicalHelper.get(TagPrefix.gemExquisite, material),
                    3, 4, 1000, 1800);
        }
    }

    private static void addGemAggregationRecipe(Consumer<FinishedRecipe> provider, String id, ItemStack dust,
                                                ItemStack output, int circuit, int dustCount, int water,
                                                int duration) {
        if (output.isEmpty()) {
            return;
        }
        VividRecipeTypes.CRYSTAL_AGGREGATION_RECIPES.recipeBuilder("vividtech_gem_" + id + "_" + circuit)
                .circuitMeta(circuit)
                .inputItems(dust.copyWithCount(dustCount))
                .inputFluids(GTMaterials.DistilledWater.getFluid(water))
                .outputItems(output.copy())
                .blastFurnaceTemp(2700)
                .EUt(GTValues.VA[GTValues.MV])
                .duration(duration)
                .addData("vividtech_gem_aggregation", true)
                .save(provider);
    }

    private static void addAtmosphericCollectionRecipes(Consumer<FinishedRecipe> provider) {
        addAtmosphericCollectionUnitRecipe(provider, "solder",
                GTMaterials.SolderingAlloy.getFluid(1152));
        addAtmosphericCollectionUnitRecipe(provider, "tin",
                GTMaterials.Tin.getFluid(2304));

        var type = VividRecipeTypes.ATMOSPHERIC_COLLECTION_RECIPES;
        // 自动冷凝：液态空气
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_OVERWORLD,
                new ResourceLocation("minecraft", "overworld"), GTMaterials.LiquidAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_CONDENSE);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_ANCIENT_WORLD,
                new ResourceLocation("kubejs", "ancient_world"), GTMaterials.LiquidAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_CONDENSE);
        addAtmosphericPersonalCollectionRecipe(type, provider, GTMaterials.LiquidAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_CONDENSE);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_NETHER,
                new ResourceLocation("minecraft", "the_nether"), GTMaterials.LiquidNetherAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_CONDENSE);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_END,
                new ResourceLocation("minecraft", "the_end"), GTMaterials.LiquidEnderAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_CONDENSE);

        // 普通集气：气态空气
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_OVERWORLD,
                new ResourceLocation("minecraft", "overworld"), GTMaterials.Air.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_COLLECT);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_ANCIENT_WORLD,
                new ResourceLocation("kubejs", "ancient_world"), GTMaterials.Air.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_COLLECT);
        addAtmosphericPersonalCollectionRecipe(type, provider, GTMaterials.Air.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_COLLECT);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_NETHER,
                new ResourceLocation("minecraft", "the_nether"), GTMaterials.NetherAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_COLLECT);
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_END,
                new ResourceLocation("minecraft", "the_end"), GTMaterials.EnderAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_COLLECT);

        // BarnardaAir 只有气态，两种模式通用
        addAtmosphericCollectionRecipe(type, provider, AtmosphericCollectionUnitMachine.SOURCE_BARNARDA,
                new ResourceLocation("kubejs", "barnarda"), GTLMaterials.BarnardaAir.getFluid(10_000),
                AtmosphericCollectionUnitMachine.MODE_ANY);
    }

    private static void addAtmosphericCollectionUnitRecipe(Consumer<FinishedRecipe> provider, String solderType,
                                                            FluidStack solder) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder("atmospheric_collection_unit_" + solderType)
                .inputItems(GTBlocks.CASING_ALUMINIUM_FROSTPROOF.asStack(4))
                .inputItems(TagPrefix.frameGt, GTMaterials.Aluminium, 4)
                .inputItems(CustomTags.MV_CIRCUITS, 8)
                .inputItems(GTItems.ELECTRIC_PUMP_MV, 8)
                .inputItems(GTItems.ELECTRIC_MOTOR_MV, 8)
                .inputItems(TagPrefix.rotor, GTMaterials.StainlessSteel, 8)
                .inputFluids(solder)
                .outputItems(VividMachines.ATMOSPHERIC_COLLECTION_UNIT.asStack())
                .EUt(GTValues.VA[GTValues.MV])
                .duration(20 * 20)
                .save(provider);
    }

    private static void addAtmosphericCollectionRecipe(com.gregtechceu.gtceu.api.recipe.GTRecipeType type,
                                                       Consumer<FinishedRecipe> provider, String source,
                                                       ResourceLocation dimension, FluidStack output,
                                                       String mode) {
        type.recipeBuilder("atmospheric_collection_" + source + recipeModeSuffix(mode))
                .EUt(GTValues.VA[GTValues.MV])
                .duration(20 * 10)
                .outputFluids(output)
                .addData(AtmosphericCollectionUnitMachine.SOURCE_KEY, source)
                .addData(AtmosphericCollectionUnitMachine.MODE_KEY, mode)
                .dimension(dimension)
                .save(provider);
    }

    private static void addAtmosphericPersonalCollectionRecipe(com.gregtechceu.gtceu.api.recipe.GTRecipeType type,
                                                               Consumer<FinishedRecipe> provider, FluidStack output,
                                                               String mode) {
        type.recipeBuilder("atmospheric_collection_personal" + recipeModeSuffix(mode))
                .EUt(GTValues.VA[GTValues.MV])
                .duration(20 * 10)
                .outputFluids(output)
                .addData(AtmosphericCollectionUnitMachine.SOURCE_KEY,
                        AtmosphericCollectionUnitMachine.SOURCE_PERSONAL)
                .addData(AtmosphericCollectionUnitMachine.MODE_KEY, mode)
                .addCondition(new AvaritiaPersonalDimensionCondition())
                .save(provider);
    }

    private static String recipeModeSuffix(String mode) {
        return AtmosphericCollectionUnitMachine.MODE_CONDENSE.equals(mode) ? "" : "_" + mode;
    }

    private static ItemStack item(String namespace, String path) {
        Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(namespace, path));
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
    }

    private static ItemStack item(String namespace, String path, int count) {
        ItemStack stack = item(namespace, path);
        if (!stack.isEmpty()) {
            stack.setCount(count);
        }
        return stack;
    }

    private record PlantBallSource(String id, Object input, int itemsPerBall) {}

    /** GT 压缩机中所有能产出植物球的单步材料。 */
    private static final List<PlantBallSource> PLANT_BALL_SOURCES = List.of(
            new PlantBallSource("sapling", ItemTags.SAPLINGS, 1),
            new PlantBallSource("wheat", Items.WHEAT, 8),
            new PlantBallSource("potato", Items.POTATO, 8),
            new PlantBallSource("carrot", Items.CARROT, 8),
            new PlantBallSource("cactus", Items.CACTUS, 8),
            new PlantBallSource("sugar_cane", Items.SUGAR_CANE, 8),
            new PlantBallSource("brown_mushroom", Items.BROWN_MUSHROOM, 8),
            new PlantBallSource("red_mushroom", Items.RED_MUSHROOM, 8),
            new PlantBallSource("beetroot", Items.BEETROOT, 8),
            new PlantBallSource("moss_block", Items.MOSS_BLOCK, 8),
            new PlantBallSource("nether_wart_block", Items.NETHER_WART_BLOCK, 8),
            new PlantBallSource("crimson_stem", Items.CRIMSON_STEM, 8),
            new PlantBallSource("warped_stem", Items.WARPED_STEM, 8),
            new PlantBallSource("brain_coral", Items.BRAIN_CORAL, 8),
            new PlantBallSource("bubble_coral", Items.BUBBLE_CORAL, 8),
            new PlantBallSource("fire_coral", Items.FIRE_CORAL, 8),
            new PlantBallSource("tube_coral", Items.TUBE_CORAL, 8),
            new PlantBallSource("horn_coral", Items.HORN_CORAL, 8));

    private static GTRecipeBuilder plantBallVariant(GTRecipeType type, String recipeName, PlantBallSource source,
                                                    int plantBalls, int circuit) {
        GTRecipeBuilder builder = type.recipeBuilder(recipeName + "_" + source.id())
                .inputItems(source.input(), source.itemsPerBall() * plantBalls)
                .EUt(GTValues.VA[GTValues.EV])
                .duration(200);
        if (circuit > 0) {
            builder.circuitMeta(circuit);
        }
        return builder;
    }

    private static void addForgingInputBusRecipes(Consumer<FinishedRecipe> provider) {
        addVirtualShapePartRecipes(provider, "forging_input_bus",
                GTMachines.ITEM_IMPORT_BUS, VividMachines.FORGING_INPUT_BUS);
    }

    private static void addCastingInputHatchRecipes(Consumer<FinishedRecipe> provider) {
        addVirtualShapePartRecipes(provider, "casting_input_hatch",
                GTMachines.FLUID_IMPORT_HATCH, VividMachines.CASTING_INPUT_HATCH);
    }

    private static void addVirtualShapePartRecipes(Consumer<FinishedRecipe> provider, String recipeId,
                                                   MachineDefinition[] baseParts,
                                                   MachineDefinition[] outputs) {
        for (int tier : VividMachines.MOLD_INPUT_PART_TIERS) {
            ItemEntry<Item> piston = electricPistonForTier(tier);
            if (piston == null || baseParts[tier] == null || outputs[tier] == null) {
                continue;
            }
            String tierName = GTValues.VN[tier].toLowerCase(Locale.ROOT);
            addVirtualShapePartRecipe(provider, recipeId, tier, tierName, piston, baseParts[tier], outputs[tier],
                    true);
            addVirtualShapePartRecipe(provider, recipeId, tier, tierName, piston, baseParts[tier], outputs[tier],
                    false);
        }
    }

    private static void addVirtualShapePartRecipe(Consumer<FinishedRecipe> provider, String recipeId, int tier,
                                                  String tierName, ItemEntry<Item> piston,
                                                  MachineDefinition basePart, MachineDefinition output,
                                                  boolean solder) {
        GTRecipeTypes.ASSEMBLER_RECIPES.recipeBuilder(
                        recipeId + "_" + tierName + (solder ? "_solder" : "_tin"))
                .inputItems(basePart.asStack())
                .inputItems(CustomTags.CIRCUITS_ARRAY[tier], 1)
                .inputItems(piston, 1)
                .inputFluids(solder ? GTMaterials.SolderingAlloy.getFluid(144) : GTMaterials.Tin.getFluid(288))
                .outputItems(output.asStack())
                .EUt(GTValues.VA[tier]).duration(20 * 10)
                .save(provider);
    }

    private static ItemEntry<Item> electricPistonForTier(int tier) {
        return switch (tier) {
            case GTValues.LV -> GTItems.ELECTRIC_PISTON_LV;
            case GTValues.MV -> GTItems.ELECTRIC_PISTON_MV;
            case GTValues.HV -> GTItems.ELECTRIC_PISTON_HV;
            case GTValues.EV -> GTItems.ELECTRIC_PISTON_EV;
            case GTValues.IV -> GTItems.ELECTRIC_PISTON_IV;
            case GTValues.LuV -> GTItems.ELECTRIC_PISTON_LUV;
            case GTValues.ZPM -> GTItems.ELECTRIC_PISTON_ZPM;
            case GTValues.UV -> GTItems.ELECTRIC_PISTON_UV;
            case GTValues.UHV -> GTItems.ELECTRIC_PISTON_UHV;
            case GTValues.UEV -> GTItems.ELECTRIC_PISTON_UEV;
            case GTValues.UIV -> GTItems.ELECTRIC_PISTON_UIV;
            case GTValues.UXV -> GTItems.ELECTRIC_PISTON_UXV;
            case GTValues.OpV -> GTItems.ELECTRIC_PISTON_OpV;
            default -> null;
        };
    }

}
