package net.typho.create_air_conveyors

import com.simibubi.create.content.kinetics.chainConveyor.ChainConveyorBlockEntity
import com.simibubi.create.infrastructure.ponder.scenes.fluid.HosePulleyScenes.level
import net.minecraft.core.BlockPos
import net.minecraft.world.level.Level
import net.minecraft.world.phys.Vec3

interface ChainConveyorBlockEntityConnectionStatsExtension {
    var `create_air_conveyors$target`: BlockPos?

    fun `create_air_conveyors$getAbsoluteTarget`(level: Level): Vec3

    fun `create_air_conveyors$getTangentAngle`(entity: ChainConveyorBlockEntity): Float

    fun `create_air_conveyors$getOppositeTangentAngle`(entity: ChainConveyorBlockEntity): Float

    fun `create_air_conveyors$getChainLength`(entity: ChainConveyorBlockEntity): Float = `create_air_conveyors$getStart`(entity).distanceTo(`create_air_conveyors$getEnd`(entity)).toFloat()

    fun `create_air_conveyors$getStart`(entity: ChainConveyorBlockEntity): Vec3

    fun `create_air_conveyors$getEnd`(entity: ChainConveyorBlockEntity): Vec3
}