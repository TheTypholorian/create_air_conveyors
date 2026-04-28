package net.typho.create_air_conveyors.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import net.minecraft.world.phys.Vec3;
import net.typho.create_air_conveyors.ChainConveyorBlockEntityConnectionStatsExtension;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ChainConveyorBlockEntity.class)
public class ChainConveyorBlockEntityMixin {
    @Redirect(
            method = "tick",
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;tangentAngle:F",
                    opcode = Opcodes.GETFIELD
            )
    )
    private float tick(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        ChainConveyorBlockEntityConnectionStatsExtension ext = (ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance;
        return ext.create_air_conveyors$getTangentAngle((ChainConveyorBlockEntity) (Object) this);
    }

    @Redirect(
            method = "getPackagePosition",
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;chainLength:F",
                    opcode = Opcodes.GETFIELD
            )
    )
    private float getPackagePosition(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        ChainConveyorBlockEntityConnectionStatsExtension ext = (ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance;
        return ext.create_air_conveyors$getChainLength((ChainConveyorBlockEntity) (Object) this);
    }

    @Redirect(
            method = {
                    "updateBoxWorldPositions",
                    "getPackagePosition",
                    "updateChainShapes",
                    "forPointsAlongChains"
            },
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;start:Lnet/minecraft/world/phys/Vec3;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private Vec3 getStart(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        ChainConveyorBlockEntityConnectionStatsExtension ext = (ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance;
        return ext.create_air_conveyors$getStart((ChainConveyorBlockEntity) (Object) this);
    }

    @Redirect(
            method = {
                    "updateBoxWorldPositions",
                    "getPackagePosition",
                    "updateChainShapes",
                    "forPointsAlongChains"
            },
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;end:Lnet/minecraft/world/phys/Vec3;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private Vec3 getEnd(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        ChainConveyorBlockEntityConnectionStatsExtension ext = (ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance;
        return ext.create_air_conveyors$getEnd((ChainConveyorBlockEntity) (Object) this);
    }
}
