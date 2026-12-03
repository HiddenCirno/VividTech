package com.vividtech.client.renderer.machine;

import org.gtlcore.gtlcore.GTLCore;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.client.renderer.machine.MachineRenderer;
import com.gregtechceu.gtceu.client.util.StaticFaceBakery;

import com.lowdragmc.lowdraglib.client.model.ModelFactory;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Space elevator mechanical casing on every side, with the HPCA advanced computation panel on the
 * front face.
 */
public class SpaceElevatorMainframeRenderer extends MachineRenderer {

    private static final ResourceLocation BASE = GTLCore.id("block/space_elevator_mechanical_casing");
    private static final ResourceLocation FRONT = GTCEu.id("block/overlay/machine/hpca/advanced_computation");

    public SpaceElevatorMainframeRenderer() {
        super(GTCEu.id("block/cube/all"));
        setTextureOverride(Map.of("all", BASE));
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void renderMachine(List<BakedQuad> quads, MachineDefinition definition, @Nullable MetaMachine machine,
                              Direction frontFacing, @Nullable Direction side, RandomSource rand,
                              @Nullable Direction modelFacing, ModelState modelState) {
        super.renderMachine(quads, definition, machine, frontFacing, side, rand, modelFacing, modelState);
        // Blocks only draw the panel on their actual front. Items have no front facing, so keep the
        // panel on the model's own front for the item renderer.
        if (machine != null && side != frontFacing) return;
        Direction facing = modelFacing == null ? Direction.NORTH : modelFacing;
        quads.add(StaticFaceBakery.bakeFace(StaticFaceBakery.SLIGHTLY_OVER_BLOCK, facing,
                ModelFactory.getBlockSprite(FRONT), modelState, -1, 0, true, true));
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void onPrepareTextureAtlas(ResourceLocation atlasName, Consumer<ResourceLocation> register) {
        super.onPrepareTextureAtlas(atlasName, register);
        if (atlasName.equals(TextureAtlas.LOCATION_BLOCKS)) {
            register.accept(FRONT);
        }
    }
}
