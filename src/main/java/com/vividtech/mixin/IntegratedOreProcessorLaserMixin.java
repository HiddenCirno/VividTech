package com.vividtech.mixin;

import com.vividtech.common.compat.GTLIntegratedOreProcessorCompat;

import org.gtlcore.gtlcore.common.data.machines.MultiBlockMachineA;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Runs after GTLCore has registered its integrated ore processor definition and
 * wraps the generated pattern so its casing accepts one laser target hatch.
 */
@Mixin(MultiBlockMachineA.class)
public abstract class IntegratedOreProcessorLaserMixin {

    @Inject(method = "<clinit>", at = @At("TAIL"), remap = false, require = 1)
    private static void vividtech$allowLaserTargetHatch(CallbackInfo ci) {
        GTLIntegratedOreProcessorCompat.install();
    }
}
