package net.typho.create_air_conveyors.client

import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.typho.create_air_conveyors.AirConveyorBlockEntity

class AirConveyorRenderer(
    context: BlockEntityRendererProvider.Context
) : KineticBlockEntityRenderer<AirConveyorBlockEntity>(context) {
}