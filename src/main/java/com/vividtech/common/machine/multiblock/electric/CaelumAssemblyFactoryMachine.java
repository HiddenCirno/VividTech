package com.vividtech.common.machine.multiblock.electric;

import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

/**
 * “苍穹”先进自动组装工厂。
 *
 * <p>支持装配线、部件装配线和电路装配线三种配方类型，使用螺丝刀潜行右击循环切换。
 * 部件装配线不额外检查外壳 CATier，直接由机器正常的 EUt 等级决定能否执行。</p>
 */
public class CaelumAssemblyFactoryMachine extends WorkableElectricMultiblockMachine {

    public CaelumAssemblyFactoryMachine(IMachineBlockEntity holder, Object... args) {
        super(holder, args);
    }

    @Override
    protected InteractionResult onScrewdriverClick(Player playerIn, InteractionHand hand, Direction gridSide,
                                                   BlockHitResult hitResult) {
        if (isRemote() || !playerIn.isShiftKeyDown()) {
            return super.onScrewdriverClick(playerIn, hand, gridSide, hitResult);
        }

        GTRecipeType[] recipeTypes = getRecipeTypes();
        if (recipeTypes.length <= 1) {
            return super.onScrewdriverClick(playerIn, hand, gridSide, hitResult);
        }

        setActiveRecipeType((getActiveRecipeType() + 1) % recipeTypes.length);
        markDirty();
        notifyBlockUpdate();
        getRecipeLogic().resetRecipeLogic();
        playerIn.displayClientMessage(Component.translatable(
                "vividtech.machine.caelum_assembly_factory.mode.changed",
                Component.translatable(getRecipeType().registryName.toLanguageKey())), true);
        playerIn.swing(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public void addDisplayText(List<Component> textList) {
        super.addDisplayText(textList);
        if (isFormed()) {
            textList.add(Component.translatable("vividtech.machine.caelum_assembly_factory.mode",
                    Component.translatable(getRecipeType().registryName.toLanguageKey())));
        }
    }
}
