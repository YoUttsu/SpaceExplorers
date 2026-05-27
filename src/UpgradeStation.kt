package exercises.spaceShip

import BattleShip
import CargoShip
import ExplorerShip
import Fleet
import Resource.*
import SpaceShip

class UpgradeStation {
    private val upgradeRequirements = mapOf(
        1 to mapOf(Copper to 2, Iron to 2),
        2 to mapOf(Iron to 5, RedStone to 2),
        3 to mapOf(RedStone to 2, Gold to 2),
        4 to mapOf(RedStone to 3, Gold to 3),
        5 to mapOf(RedStone to 5, Gold to 5),
        6 to mapOf(Gold to 3, Lapis to 2),
        7 to mapOf(Gold to 5, Lapis to 7),
        8 to mapOf(Lapis to 3, Diamonds to 3),
        9 to mapOf(Diamonds to 7, Netherite to 2),
    )

    fun upgradeShip(spaceShip: SpaceShip, fleet: Fleet, upgradeHistory: MutableList<UpgradeHistory>): Boolean {
        if (spaceShip.level == 9) {
            println("max level reached")
            upgradeHistory.add(
                UpgradeHistory(
                    spaceShip,
                    "this ship couldn't get upgraded due to already reaching max level",
                    spaceShip.level
                )
            )
            return false
        }
        val resourcesRequired = upgradeRequirements[spaceShip.level + 1]
        resourcesRequired?.forEach { (resource, amount) ->
            if (fleet.cargo[resource]!! < amount) {
                upgradeHistory.add(
                    UpgradeHistory(
                        spaceShip,
                        "this ship could't get upgreaded because of lack of resources",
                        spaceShip.level
                    )
                )
                println("not enough cargo")
                return false
            }
        }
        resourcesRequired?.forEach { (resource, amount) ->
            fleet.cargo[resource] = fleet.cargo[resource]!! - amount
        }
        spaceShip.level++
        spaceShip.maxFuel += 25
        spaceShip.maxCargo += 25
        spaceShip.maxCrew += 25
        when (spaceShip) {
            is BattleShip -> spaceShip.maxCrew += 25
            is CargoShip -> spaceShip.maxCargo += 25
            is ExplorerShip -> spaceShip.maxFuel += 25
        }
        upgradeHistory.add(UpgradeHistory(spaceShip, "this ship successfully upgraded to level", spaceShip.level))
        return true
    }

    override fun toString(): String {
        return """
            $upgradeRequirements
            to upgrade a ship :
            upgrade [shipId]
        """.trimIndent()
    }
}