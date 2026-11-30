package com.vividtech.common.compat;

import org.gtlcore.gtlcore.common.data.machines.MultiBlockMachineA;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.BlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.api.pattern.TraceabilityPredicate;
import com.gregtechceu.gtceu.api.pattern.predicates.SimplePredicate;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import com.lowdragmc.lowdraglib.utils.BlockInfo;

import net.minecraft.world.level.block.Block;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

/**
 * Adds laser target hatch support to GTLCore's Integrated Ore Processor.
 *
 * <p>GTLCore builds this machine's pattern in its static initializer, so the
 * pattern factory is wrapped after that initializer finishes. The wrapper adds
 * the {@link PartAbility#INPUT_LASER} candidate to the machine casing predicate,
 * leaving the original casing/energy/parallel constraints untouched.</p>
 */
public final class GTLIntegratedOreProcessorCompat {

    private static final int CASING_MIN_COUNT = 60;

    private GTLIntegratedOreProcessorCompat() {}

    public static void install() {
        try {
            MultiblockMachineDefinition definition = MultiBlockMachineA.INTEGRATED_ORE_PROCESSOR;
            Supplier<BlockPattern> original = definition.getPatternFactory();
            definition.setPatternFactory(() -> allowLaserTargetHatch(original.get()));
        } catch (RuntimeException | LinkageError e) {
            GTCEu.LOGGER.warn("[VividTech] Failed to add laser target hatch support to GTLCore integrated ore processor", e);
        }
    }

    private static BlockPattern allowLaserTargetHatch(BlockPattern pattern) {
        TraceabilityPredicate casing = findCasingPredicate(pattern);
        if (casing == null || containsAbility(casing, PartAbility.INPUT_LASER)) {
            return pattern;
        }

        TraceabilityPredicate laser = Predicates.abilities(PartAbility.INPUT_LASER)
                .setMaxGlobalLimited(1)
                .setPreviewCount(1);
        casing.common.addAll(laser.common);
        casing.limited.addAll(laser.limited);
        casing.sort();
        return pattern;
    }

    private static TraceabilityPredicate findCasingPredicate(BlockPattern pattern) {
        try {
            Field field = BlockPattern.class.getDeclaredField("blockMatches");
            field.setAccessible(true);
            TraceabilityPredicate[][][] matches = (TraceabilityPredicate[][][]) field.get(pattern);
            if (matches == null) {
                return null;
            }

            Set<TraceabilityPredicate> seen = new HashSet<>();
            TraceabilityPredicate byBlock = null;
            TraceabilityPredicate byCount = null;
            for (TraceabilityPredicate[][] plane : matches) {
                for (TraceabilityPredicate[] row : plane) {
                    for (TraceabilityPredicate predicate : row) {
                        if (predicate == null || !seen.add(predicate)) {
                            continue;
                        }
                        if (byBlock == null && containsBlock(predicate, GTBlocks.CASING_STAINLESS_CLEAN.get())) {
                            byBlock = predicate;
                        }
                        if (byCount == null && containsMinCount(predicate, CASING_MIN_COUNT)) {
                            byCount = predicate;
                        }
                    }
                }
            }
            return byBlock != null ? byBlock : byCount;
        } catch (ReflectiveOperationException | RuntimeException e) {
            GTCEu.LOGGER.warn("[VividTech] Failed to inspect GTLCore integrated ore processor pattern", e);
            return null;
        }
    }

    private static boolean containsBlock(TraceabilityPredicate predicate, Block block) {
        for (SimplePredicate simple : predicate.common) {
            if (containsBlock(simple, block)) return true;
        }
        for (SimplePredicate simple : predicate.limited) {
            if (containsBlock(simple, block)) return true;
        }
        return false;
    }

    private static boolean containsBlock(SimplePredicate predicate, Block block) {
        if (predicate.candidates == null) {
            return false;
        }
        try {
            BlockInfo[] candidates = predicate.candidates.get();
            if (candidates == null) {
                return false;
            }
            for (BlockInfo candidate : candidates) {
                if (candidate.getBlockState().getBlock() == block) {
                    return true;
                }
            }
        } catch (RuntimeException | LinkageError ignored) {
            // A predicate may depend on optional registries; absence just means "not this predicate".
        }
        return false;
    }

    private static boolean containsMinCount(TraceabilityPredicate predicate, int minCount) {
        return predicate.limited.stream().anyMatch(simple -> simple.minCount == minCount);
    }

    private static boolean containsAbility(TraceabilityPredicate predicate, PartAbility ability) {
        for (Block candidate : ability.getAllBlocks()) {
            if (containsBlock(predicate, candidate)) {
                return true;
            }
        }
        return false;
    }
}
