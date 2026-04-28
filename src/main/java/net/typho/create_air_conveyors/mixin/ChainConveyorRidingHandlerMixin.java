package net.typho.create_air_conveyors.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorRidingHandler;
import net.minecraft.world.phys.Vec3;
import net.typho.create_air_conveyors.ChainConveyorBlockEntityConnectionStatsExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ChainConveyorRidingHandler.class)
public class ChainConveyorRidingHandlerMixin {
    @Redirect(
            method = "updateTargetPosition",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;tangentAngle()F"
            )
    )
    private static float updateTargetPosition(
            ChainConveyorBlockEntity.ConnectionStats instance,
            @Local(argsOnly = true) ChainConveyorBlockEntity blockEntity
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getTangentAngle(blockEntity);
    }

    @Redirect(
            method = {
                    "clientTick",
                    "updateTargetPosition"
            },
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;chainLength()F"
            )
    )
    private static float clientTick1(
            ChainConveyorBlockEntity.ConnectionStats instance,
            @Local ChainConveyorBlockEntity blockEntity
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getChainLength(blockEntity);
    }

    @Redirect(
            method = "clientTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;start()Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private static Vec3 clientTick2(
            ChainConveyorBlockEntity.ConnectionStats instance,
            @Local ChainConveyorBlockEntity blockEntity
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getStart(blockEntity);
    }

    @Redirect(
            method = "clientTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;end()Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private static Vec3 clientTick3(
            ChainConveyorBlockEntity.ConnectionStats instance,
            @Local ChainConveyorBlockEntity blockEntity
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getEnd(blockEntity);
    }
}
