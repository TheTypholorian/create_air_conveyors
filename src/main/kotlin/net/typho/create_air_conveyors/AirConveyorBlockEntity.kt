package net.typho.create_air_conveyors

import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity
import com.simibubi.create.content.contraptions.StructureTransform
import com.simibubi.create.content.kinetics.base.KineticBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.Clearable
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

class AirConveyorBlockEntity(
    typeIn: BlockEntityType<*>,
    pos: BlockPos,
    state: BlockState
) : KineticBlockEntity(typeIn, pos, state), TransformableBlockEntity, Clearable {
    override fun transform(
        blockEntity: BlockEntity?,
        transform: StructureTransform?
    ) {
        TODO("Not yet implemented")
    }

    override fun clearContent() {
        TODO("Not yet implemented")
    }
}