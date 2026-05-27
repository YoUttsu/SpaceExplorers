import Resource.*

class Fleet {
    var money = 1000
    val ships = mutableListOf<SpaceShip>()

    val cargo =
        mutableMapOf(Copper to 0, Iron to 0, RedStone to 0, Gold to 0, Lapis to 0, Diamonds to 0, Netherite to 0, Oxygen to 1000, Food to 1000, Water to 1000, Uranium to 0)

    var powerReactorOutput = 100
    val powerAllocations = mutableMapOf("oxygen" to 40, "shields" to 10, "farming" to 20)

    var temperature = 20
    var radiationLevel = 0

    fun currentCargo(): Int {
        var sum = 0
        cargo.forEach { (_, value) -> sum += value }
        return sum
    }

    fun totalFuel(): Int {
        return ships.sumOf { it.fuel }
    }

    fun totalCrew(): Int {
        return ships.sumOf { it.crewSize }
    }

    fun totalCargoCapacity(): Int {
        return ships.sumOf { it.maxCargo }
    }

    override fun toString(): String {
        val shipsStringBuider = StringBuilder("\n")
        val resourceStringBuider = StringBuilder("\n")
        for (ship in ships) {
            shipsStringBuider.append(ship.toString() + "\n")
        }
        cargo.forEach { (key, amount) -> resourceStringBuider.append("$key $amount \n") }
        return "Money:$money Space Rupee Fuel : ${totalFuel()}, Crew: ${totalCrew()}, CargoCapacity : ${totalCargoCapacity()} $shipsStringBuider $resourceStringBuider"
    }
}