package net.typho.create_air_conveyors.mixin;

import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.visual.AbstractBlockEntityVisual;
import net.minecraft.world.phys.Vec3;
import net.typho.create_air_conveyors.ChainConveyorBlockEntityConnectionStatsExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ChainConveyorVisual.class)
public abstract class ChainConveyorVisualMixin extends AbstractBlockEntityVisual<ChainConveyorBlockEntity> {
    public ChainConveyorVisualMixin(VisualizationContext ctx, ChainConveyorBlockEntity blockEntity, float partialTick) {
        super(ctx, blockEntity, partialTick);
    }

    @Redirect(
            method = "setupGuards",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;start()Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private Vec3 setupGuards1(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getStart(blockEntity);
    }

    @Redirect(
            method = "setupGuards",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity$ConnectionStats;end()Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private Vec3 setupGuards2(
            ChainConveyorBlockEntity.ConnectionStats instance
    ) {
        return ((ChainConveyorBlockEntityConnectionStatsExtension) (Object) instance).create_air_conveyors$getEnd(blockEntity);
    }
}
