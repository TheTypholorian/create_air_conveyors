package net.typho.create_air_conveyors.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import com.simibubi.create.content.logistics.packagePort.PackagePortTarget;
import net.typho.create_air_conveyors.ChainConveyorBlockEntityConnectionStatsExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PackagePortTarget.ChainConveyorFrogportTarget.class)
public class PackagePortTargetChainConveyorFrogportTargetMixin {
    @Redirect(
            method = "register",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;chainLength()F"
            )
    )
    private static float clientTick(
            ChainConveyorBlockEntity.ConnectionStats instance,
            @Local(ordinal = 1) ChainConveyorBlockEntity blockEntity
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getChainLength(blockEntity);
    }
}
