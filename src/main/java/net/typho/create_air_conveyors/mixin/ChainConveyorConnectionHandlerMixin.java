package net.typho.create_air_conveyors.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorConnectionHandler;
import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ChainConveyorConnectionHandler.class)
public class ChainConveyorConnectionHandlerMixin {
    @Shadow
    private static BlockPos firstPos;

    @Redirect(
            method = "validateAndConnect",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/BlockPos;equals(Ljava/lang/Object;)Z"
            )
    )
    private static boolean validateAndConnect(
            BlockPos pos,
            Object o,
            @Local(argsOnly = true) Player player
    ) {
        return SableCompanion.INSTANCE.distanceSquaredWithSubLevels(player.level(), pos.getCenter(), firstPos.getCenter()) < 0.5;
    }

    @Redirect(
            method = "validateAndConnect",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/BlockPos;closerThan(Lnet/minecraft/core/Vec3i;D)Z"
            )
    )
    private static boolean validateAndConnect(
            BlockPos pos,
            Vec3i otherPos,
            double v,
            @Local(argsOnly = true) Player player
    ) {
        return SableCompanion.INSTANCE.distanceSquaredWithSubLevels(player.level(), pos.getCenter(), Vec3.atCenterOf(otherPos)) < v * v;
    }

    @Redirect(
            method = "validateAndConnect",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/phys/Vec3;atLowerCornerOf(Lnet/minecraft/core/Vec3i;)Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private static Vec3 validateAndConnect(
            Vec3i toCopy,
            @Local(argsOnly = true) Player player,
            @Local(argsOnly = true) BlockPos pos
    ) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(player.level(), (Position) firstPos.getCenter()).subtract(SableCompanion.INSTANCE.projectOutOfSubLevel(player.level(), (Position) pos.getCenter()));
    }

    @ModifyArg(
            method = "validateAndConnect",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/simibubi/create/content/kinetics/chainConveyor/ChainConveyorBlockEntity;getChainCost(Lnet/minecraft/core/BlockPos;)I"
            )
    )
    private static BlockPos validateAndConnect(
            BlockPos connection,
            @Local(argsOnly = true) Player player,
            @Local(argsOnly = true) BlockPos pos
    ) {
        return BlockPos.containing(SableCompanion.INSTANCE.projectOutOfSubLevel(player.level(), (Position) firstPos.getCenter()).subtract(SableCompanion.INSTANCE.projectOutOfSubLevel(player.level(), (Position) pos.getCenter())));
    }
}
