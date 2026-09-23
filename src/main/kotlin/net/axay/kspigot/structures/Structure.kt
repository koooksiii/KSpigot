package net.axay.kspigot.structures

import net.axay.kspigot.extensions.bukkit.worldOrException
import net.axay.kspigot.extensions.geometry.SimpleLocation3D
import net.axay.kspigot.particles.KSpigotParticle
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.block.data.BlockData
import org.bukkit.entity.Entity
import org.bukkit.entity.EntitySnapshot
import org.bukkit.entity.EntityType

interface StructureData {
    fun createAt(loc: Location)
}

class SingleStructureData(
    val location: SimpleLocation3D,
    val structureData: StructureData,
)

data class Structure(
    val structureData: Set<SingleStructureData>,
) {
    constructor(vararg structureDataSets: Set<SingleStructureData>)
        : this(structureDataSets.flatMapTo(HashSet()) { it })
}

data class StructureDataMaterial(
    val material: Material,
) : StructureData {
    override fun createAt(loc: Location) {
        loc.block.type = material
    }
}

data class StructureDataBlock(
    val material: Material,
    val blockData: BlockData,
) : StructureData {
    constructor(block: Block) : this(block.type, block.blockData)

    override fun createAt(loc: Location) {
        loc.block.let {
            it.type = material
            it.blockData = blockData
        }
    }
}

/**
 * Spawns an entity of the given [entityType].
 *
 * If a [snapshot] is present, the entity is recreated from it,
 * which restores the full state of the captured entity.
 */
data class StructureDataEntity(
    val entityType: EntityType,
    val snapshot: EntitySnapshot?,
) : StructureData {
    constructor(entity: Entity) : this(entity.type, entity.createSnapshot())
    constructor(entityType: EntityType) : this(entityType, null)

    override fun createAt(loc: Location) {
        if (snapshot != null) {
            snapshot.createEntity(loc)
        } else {
            loc.worldOrException.spawnEntity(loc, entityType)
        }
    }
}

data class StructureDataParticle(
    val particle: KSpigotParticle,
) : StructureData {
    override fun createAt(loc: Location) {
        particle.spawnAt(loc)
    }
}
