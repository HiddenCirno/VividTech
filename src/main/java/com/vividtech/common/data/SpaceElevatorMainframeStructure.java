package com.vividtech.common.data;

import com.vividtech.mixin.BlockPatternAccessor;

import org.gtlcore.gtlcore.common.data.GTLBlocks;
import org.gtlcore.gtlcore.common.data.machines.AdvancedMultiBlockMachineB;

import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.BlockPattern;
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate;
import com.gregtechceu.gtceu.api.pattern.predicates.PredicateBlocks;
import com.gregtechceu.gtceu.api.pattern.predicates.SimplePredicate;

import net.minecraft.world.level.block.Block;

import java.util.Arrays;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Lets the Space Elevator accept the VividTech mainframe in its {@code X} slots.
 * <p>
 * The mainframe is not registered to any {@code PartAbility}. Instead, the computation-hatch
 * member of the Space Elevator's {@code X} predicate is extended with the mainframe block, so the
 * two blocks share the same exact-limit slot (either one may be installed, but not both).
 */
public final class SpaceElevatorMainframeStructure {

    private static boolean patched;
    private static boolean logged;

    private SpaceElevatorMainframeStructure() {}

    public static void patch() {
        if (patched) return;
        patched = true;
        var definition = AdvancedMultiBlockMachineB.SPACE_ELEVATOR;
        if (definition == null) return;
        Supplier<BlockPattern> original = definition.getPatternFactory();
        definition.setPatternFactory(() -> withMainframe(original.get()));
    }

    private static boolean containsMainframe(BlockPattern pattern) {
        Block mainframe = VividMachines.SPACE_ELEVATOR_MAINFRAME.getBlock();
        TraceabilityPredicate[][][] matches = ((BlockPatternAccessor) (Object) pattern)
                .vividtech$getBlockMatches();
        for (TraceabilityPredicate[][] layer : matches) {
            if (layer == null) continue;
            for (TraceabilityPredicate[] row : layer) {
                if (row == null) continue;
                for (TraceabilityPredicate predicate : row) {
                    if (predicate == null) continue;
                    if (containsBlock(predicate.common, candidate -> candidate == mainframe) ||
                            containsBlock(predicate.limited, candidate -> candidate == mainframe)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static BlockPattern withMainframe(BlockPattern pattern) {
        Block mainframe = VividMachines.SPACE_ELEVATOR_MAINFRAME.getBlock();
        Block casing = GTLBlocks.SPACE_ELEVATOR_MECHANICAL_CASING.get();
        TraceabilityPredicate[][][] matches = ((BlockPatternAccessor) (Object) pattern)
                .vividtech$getBlockMatches();
        for (TraceabilityPredicate[][] layer : matches) {
            if (layer == null) continue;
            for (TraceabilityPredicate[] row : layer) {
                if (row == null) continue;
                for (TraceabilityPredicate predicate : row) {
                    // The X symbol is the only Space Elevator position that combines the casing
                    // with a computation hatch predicate.
                    if (predicate == null || !containsBlock(predicate, casing)) continue;
                    addToComputationPredicate(predicate.common, mainframe);
                    addToComputationPredicate(predicate.limited, mainframe);
                }
            }
        }
        if (!logged) {
            logged = true;
            if (containsMainframe(pattern)) {
                com.gregtechceu.gtceu.GTCEu.LOGGER.info(
                        "[VividTech] Extended the Space Elevator X predicate with the central control mainframe");
            } else {
                com.gregtechceu.gtceu.GTCEu.LOGGER.error(
                        "[VividTech] Failed to extend the Space Elevator X predicate with the central control mainframe");
            }
        }
        return pattern;
    }

    private static void addToComputationPredicate(Iterable<SimplePredicate> predicates, Block mainframe) {
        if (predicates == null) return;
        for (SimplePredicate simple : predicates) {
            if (!(simple instanceof PredicateBlocks blocks)) continue;
            if (!containsBlock(blocks, block -> PartAbility.COMPUTATION_DATA_RECEPTION.isApplicable(block))) {
                continue;
            }
            if (containsBlock(blocks, mainframe)) continue;
            Block[] extended = Arrays.copyOf(blocks.blocks, blocks.blocks.length + 1);
            extended[extended.length - 1] = mainframe;
            blocks.blocks = extended;
            blocks.buildPredicate();
        }
    }

    private static boolean containsBlock(TraceabilityPredicate predicate, Block block) {
        return containsBlock(predicate.common, candidate -> candidate == block) ||
                containsBlock(predicate.limited, candidate -> candidate == block);
    }

    private static boolean containsBlock(PredicateBlocks blocks, Block block) {
        return containsBlock(blocks, candidate -> candidate == block);
    }

    private static boolean containsBlock(PredicateBlocks blocks, Predicate<Block> test) {
        for (Block block : blocks.blocks) {
            if (test.test(block)) return true;
        }
        return false;
    }

    private static boolean containsBlock(Iterable<SimplePredicate> predicates, Predicate<Block> test) {
        if (predicates == null) return false;
        for (SimplePredicate simple : predicates) {
            if (!(simple instanceof PredicateBlocks blocks)) continue;
            for (Block block : blocks.blocks) {
                if (test.test(block)) return true;
            }
        }
        return false;
    }
}
