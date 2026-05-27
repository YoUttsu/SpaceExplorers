package exercises.spaceShip

import SpaceShip
import java.util.*

interface History {
    val message: String
    val timestamp: Date
}

data class SpaceshipHistory(val ship: SpaceShip, override val message: String, override val timestamp: Date = Date()) :
    History

data class PlanetsHistory(val planet: Planet, override val message: String, override val timestamp: Date = Date()) :
    History

data class ShopHistory(override val message: String, override val timestamp: Date = Date()) : History
data class UpgradeHistory(
    val ship: SpaceShip,
    override val message: String,
    val level: Int,
    override val timestamp: Date = Date()
) : History