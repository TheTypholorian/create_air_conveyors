package net.typho.create_air_conveyors

import com.simibubi.create.content.kinetics.base.KineticBlock
import com.simibubi.create.foundation.block.IBE
import com.simibubi.create.foundation.block.IHaveBigOutline
import net.minecraft.core.Direction
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

class AirConveyorBlock(properties: Properties) : KineticBlock(properties), IBE<AirConveyorBlockEntity>, IHaveBigOutline {
    override fun getRotationAxis(state: BlockState) = Direction.Axis.Y

    override fun getBlockEntityClass() = AirConveyorBlockEntity::class.java

    override fun getBlockEntityType(): BlockEntityType<AirConveyorBlockEntity> = CreateAirConveyors.AIR_CONVEYOR_BLOCK_ENTITY.get()
}