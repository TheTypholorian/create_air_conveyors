package net.typho.create_air_conveyors

import com.simibubi.create.api.stress.BlockStressValues
import com.simibubi.create.foundation.data.AssetLookup
import com.simibubi.create.foundation.data.ModelGen.customItemModel
import com.simibubi.create.foundation.data.SharedProperties
import com.simibubi.create.foundation.data.TagGen.axeOrPickaxe
import com.tterrag.registrate.Registrate
import com.tterrag.registrate.util.entry.BlockEntityEntry
import com.tterrag.registrate.util.entry.BlockEntry
import com.tterrag.registrate.util.nullness.NonNullFunction
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.minecraft.world.level.material.MapColor
import net.neoforged.fml.common.Mod
import net.typho.create_air_conveyors.client.AirConveyorRenderer
import java.util.function.DoubleSupplier

@Mod(CreateAirConveyors.MOD_ID)
object CreateAirConveyors {
    const val MOD_ID = "create_air_conveyors"
    val REGISTRATE: Registrate = Registrate.create(MOD_ID)

    @JvmField
    val AIR_CONVEYOR: BlockEntry<AirConveyorBlock> = REGISTRATE
        .block("air_conveyor", ::AirConveyorBlock)
        .initialProperties(SharedProperties::stone)
        .properties { it.noOcclusion().mapColor(MapColor.PODZOL) }
        .transform(axeOrPickaxe())
        .blockstate { context, provider -> provider.simpleBlock(context.entry, AssetLookup.partialBaseModel(context, provider)) }
        .item()
        .transform(customItemModel())
        .register()

    @JvmField
    val AIR_CONVEYOR_BLOCK_ENTITY: BlockEntityEntry<AirConveyorBlockEntity> = REGISTRATE
        .blockEntity("air_conveyor", ::AirConveyorBlockEntity)
        // todo visual
        .validBlock(AIR_CONVEYOR)
        .renderer { NonNullFunction { c: BlockEntityRendererProvider.Context -> AirConveyorRenderer(c) } }
        .register()

    init {
        BlockStressValues.IMPACTS.registerProvider {
            if (it == AIR_CONVEYOR.value()) {
                DoubleSupplier { 1.0 }
            } else {
                null
            }
        }
    }
}
