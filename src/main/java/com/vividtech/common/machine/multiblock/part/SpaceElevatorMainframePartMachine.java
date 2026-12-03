package com.vividtech.common.machine.multiblock.part;

import org.gtlcore.gtlcore.api.machine.computation.ComputationConnections;
import org.gtlcore.gtlcore.api.machine.computation.ComputationNetwork;
import org.gtlcore.gtlcore.api.machine.computation.ComputationSource;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.NotifiableComputationContainer;
import com.gregtechceu.gtceu.common.machine.multiblock.part.OpticalComputationHatchMachine;

/**
 * Space Elevator-only computation hatch. It deliberately has no {@code PartAbility}; the Space
 * Elevator structure is extended to accept this block, so no other multiblock can use it.
 */
public class SpaceElevatorMainframePartMachine extends OpticalComputationHatchMachine {

    public static final int PROVIDED_CWUT = 128;

    public SpaceElevatorMainframePartMachine(IMachineBlockEntity holder) {
        super(holder, false);
    }

    @Override
    protected NotifiableComputationContainer createComputationContainer(Object... args) {
        return new FixedComputationSource(this, PROVIDED_CWUT);
    }

    @Override
    public boolean replacePartModelWhenFormed() {
        return false;
    }

    /**
     * The mainframe supplies its own computation instead of drawing from an optical pipe network.
     */
    private static final class FixedComputationSource extends NotifiableComputationContainer implements ComputationSource {

        private final long capacity;
        private long epoch = Long.MIN_VALUE;
        private long used;

        private FixedComputationSource(MetaMachine machine, long capacity) {
            super(machine, IO.IN, false);
            this.capacity = capacity;
        }

        private void advance() {
            long tick = ComputationNetwork.tick(getMachine().getLevel());
            if (epoch != tick) {
                epoch = tick;
                used = 0;
            }
        }

        @Override
        public long gtlcore$computationCapacity() {
            advance();
            return ComputationConnections.loaded(getMachine()) ? capacity : 0L;
        }

        @Override
        public long gtlcore$availableComputation() {
            return Math.max(0L, gtlcore$computationCapacity() - used);
        }

        @Override
        public boolean gtlcore$canBridgeComputation() {
            return true;
        }

        @Override
        public Receipt gtlcore$withdrawComputation(long amount) {
            long available = gtlcore$availableComputation();
            if (amount <= 0L || amount > available) return null;
            used += amount;
            return new Receipt(amount, () -> used -= amount);
        }
    }
}
