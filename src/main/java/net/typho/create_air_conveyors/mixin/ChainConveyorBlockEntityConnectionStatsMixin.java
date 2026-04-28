package net.typho.create_air_conveyors.mixin;

import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity;
import dev.ryanhcode.sable.companion.SableCompanion;
import net.createmod.catnip.utility.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.typho.create_air_conveyors.ChainConveyorBlockEntityConnectionStatsExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Objects;

@Mixin(ChainConveyorBlockEntity.ConnectionStats.class)
public class ChainConveyorBlockEntityConnectionStatsMixin implements ChainConveyorBlockEntityConnectionStatsExtension {
    @Unique
    private BlockPos create_air_conveyors$target;

    @Override
    public @Nullable BlockPos getCreate_air_conveyors$target() {
        return create_air_conveyors$target;
    }

    @Override
    public void setCreate_air_conveyors$target(@Nullable BlockPos pos) {
        create_air_conveyors$target = pos;
    }

    @Override
    public @NotNull Vec3 create_air_conveyors$getAbsoluteTarget(@NotNull Level level) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(level, (Position) create_air_conveyors$target.getCenter());
    }

    @Override
    public float create_air_conveyors$getTangentAngle(@NotNull ChainConveyorBlockEntity entity) {
        Vec3 connection = create_air_conveyors$getAbsoluteTarget(Objects.requireNonNull(entity.getLevel())).subtract(SableCompanion.INSTANCE.projectOutOfSubLevel(Objects.requireNonNull(entity.getLevel()), (Position) entity.getBlockPos().getCenter()));
        boolean reversed = entity.getSpeed() < 0;
        float offBranchDistance = 35f;
        float direction = Mth.RAD_TO_DEG * (float) Mth.atan2(connection.x, connection.z);
        return entity.wrapAngle(direction - offBranchDistance * (reversed ? -1 : 1));
    }

    @Override
    public float create_air_conveyors$getOppositeTangentAngle(@NotNull ChainConveyorBlockEntity entity) {
        Vec3 connection = create_air_conveyors$getAbsoluteTarget(Objects.requireNonNull(entity.getLevel())).subtract(SableCompanion.INSTANCE.projectOutOfSubLevel(Objects.requireNonNull(entity.getLevel()), (Position) entity.getBlockPos().getCenter()));
        boolean reversed = entity.getSpeed() < 0;
        float offBranchDistance = 35f;
        float direction = Mth.RAD_TO_DEG * (float) Mth.atan2(connection.x, connection.z);
        float angle = entity.wrapAngle(direction - offBranchDistance * (reversed ? -1 : 1));
        return entity.wrapAngle(angle + 180 + 2 * offBranchDistance * (reversed ? -1 : 1));
    }

    @Override
    public @NotNull Vec3 create_air_conveyors$getStart(@NotNull ChainConveyorBlockEntity entity) {
        float angle = create_air_conveyors$getTangentAngle(entity);
        return SableCompanion.INSTANCE.projectOutOfSubLevel(Objects.requireNonNull(entity.getLevel()), (Position) Vec3.atLowerCornerOf(entity.getBlockPos()))
                .add(VecHelper.rotate(new Vec3(0, 0, 1.25), angle, Direction.Axis.Y))
                .add(0, 6 / 16f, 0);
    }

    @Override
    public @NotNull Vec3 create_air_conveyors$getEnd(@NotNull ChainConveyorBlockEntity entity) {
        float angle = create_air_conveyors$getOppositeTangentAngle(entity);
        return create_air_conveyors$getAbsoluteTarget(Objects.requireNonNull(entity.getLevel()))
                .add(VecHelper.rotate(new Vec3(0, 0, 1.25), angle, Direction.Axis.Y))
                .add(0, 6 / 16f, 0);
    }
}
