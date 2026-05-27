import exercises.spaceShip.ShopHistory
import exercises.spaceShip.SpaceshipHistory

class Shop {

    fun sellShip(
        spaceShip: SpaceShip,
        fleet: Fleet,
        shopHistory: MutableList<ShopHistory>,
        spaceshipHistory: MutableList<SpaceshipHistory>
    ) {
        shopHistory.add(ShopHistory("$spaceShip sold successfully"))
        spaceshipHistory.add(SpaceshipHistory(spaceShip, "sold successfully"))
        fleet.money += 100 + spaceShip.fuel / 10 + spaceShip.crewSize / 10 + spaceShip.maxCargo / 10
    }

    fun sellResource(resource: Resource, amount: Int, fleet: Fleet, shopHistory: MutableList<ShopHistory>): Boolean {
        if ((fleet.cargo[resource] ?: 0) < amount) {
            shopHistory.add(ShopHistory("$resource with amount $amount couldn't be sold because you dont have enough amount present in cargo"))
            return false
        }
        fleet.cargo[resource] = fleet.cargo[resource]!! - amount
        fleet.money += resource.price * amount
        shopHistory.add(ShopHistory("$resource with amount $amount sold successfully"))
        return true
    }

    fun buyShip(
        spaceShip: SpaceShip,
        fleet: Fleet,
        shopHistory: MutableList<ShopHistory>,
        spaceshipHistory: MutableList<SpaceshipHistory>
    ): Boolean {
        if (fleet.money >= 500) {
            fleet.money -= 500
            fleet.ships.add(spaceShip)
            shopHistory.add(ShopHistory("$spaceShip bought with 500 space rupees"))
            spaceshipHistory.add(SpaceshipHistory(spaceShip, "bought successfully"))
            return true
        }
        shopHistory.add(ShopHistory("$spaceShip couldn't be bought because you didnt have enough money"))
        spaceshipHistory.add(SpaceshipHistory(spaceShip, "couldn't be bought because you didnt have enough money"))

        return false
    }

    fun buyFuelOrCrew(spaceShip: SpaceShip, unit: Int, fleet: Fleet, itemId: Int): Boolean {
        val neededForMax: Int
        when (itemId) {
            4 -> {
                neededForMax = spaceShip.maxFuel - spaceShip.fuel
            }

            5 -> {
                neededForMax = spaceShip.maxCrew - spaceShip.crewSize
            }

            else -> neededForMax = 0
        }
        if (unit > neededForMax) {
            return false
        }
        // unit more than max capacity
        val moneyNeeded = unit * 10
        if (moneyNeeded > fleet.money) {
            return false
        }
        //dont have enough money
        when (itemId) {
            4 -> {
                spaceShip.fuel += unit
            }

            5 -> {
                spaceShip.crewSize += unit
            }
        }
        fleet.money -= moneyNeeded
        return true
    }


    override fun toString(): String {
        return """
            Buy:-
            1 BattleShip    : 500
            2 CargoShip     : 500
            3 ExplorerShip  : 500
            4 Fuel          : 10 per Unit
            5 Crew          : 10 per Unit
            to buy anything you can use this format note:you can't buy resources 
            "shop buy [ItemId] [Units] [ShipId]" for buying fuel or crew
            "shop buy [ItemId]" for buying a ship
            sell:-
            1 Copper        : 50 per unit
            2 Iron          : 100 per unit
            3 RedStone      : 150 per unit
            4 Gold          : 200 per unit
            5 Lapis         : 250 per unit
            6 Diamonds      : 300 per unit
            7 Netherite     : 400 per unit 
            to sell anything you can use this format note:you can't sell crew alone you have to sell spaceship to sell the crew and fuel as well
            "shop sell [ItemId] [unit amount]"
            to sell spaceship 
            "shop sell spaceshipId" 
        """.trimIndent()
    }
}
