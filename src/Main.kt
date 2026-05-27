import Resource.*
import exercises.spaceShip.*
import exercises.spaceShip.Difficulty.*
import kotlin.concurrent.timer

// fleet level history using timestamp and combining all the histories done
// make classes data classes wherever needed // done
//General Points
//1. Ensure all filenames follow a proper naming convention (e.g., CamelCase.kt for Kotlin files).
//2. Format the code according to standard Kotlin style guidelines. Use consistent indentation, spacing, and line breaks.
//3.  see it in all the code// Add comments to explain complex logic in the code. Break down such logic into smaller, well-named functions for better readability.
//4. Store rates and related configurations (e.g., fleet.money += 100 + spaceShip.fuel / 10 + spaceShip. crew size / 10 + spaceShip.maxCargo / 10) in a centralized collection like a Map or configuration file. Avoid hardcoding these values.
//5. Replace static commands with a well-defined collection to store all possible commands. This ensures easier updates and better maintainability.
//6.  Ensure that commands and their associated arguments are meaningful and descriptive, making them easier to understand and use 🙂
//7.  Additionally, if possible, try to create separate files for the 1.) entity 2.) logic and functions
//
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//
//exercises.spaceShip.Planet.kt
// 	1. Encapsulate fields wherever possible by making them private and providing getter and setter methods if required. This ensures controlled access and modification of the properties. (Just think, not compulsory, and do at the end)
//	2. Convert the exercises.spaceShip.Planet class into a data class for better readability and automatic implementation of methods like toString, hashCode, and equals. Please make sure all required attributes are included in the constructor, with default values where applicable. done
//	3. Create a helper method (e.g., createPlanet) to abstract the logic for creating planets. This method can handle default values, validations, and any complex initialization logic. done
//
//
//SpaceShip.kt
//	1. Move the random initialization logic into a helper method, which can be reused across the project. This improves code readability and maintainability. done
//	2. Add default values to the constructor parameters to allow more flexible object creation. done
//	3. Evaluate whether the SpaceShip class can be made abstract by analyzing its usage. If it's not meant to be instantiated directly, mark it as abstract. done
// 	4. Add validation for critical properties such as fuel. For instance, ensure fuel values are within a reasonable range (e.g., 0 to 100). Throw exceptions or log warnings for invalid values.
//
//
//Shop.kt
//	1. Create a dedicated function or class to manage the history of sales or transactions. This improves code modularity and makes the Shop class easier to maintain. done
//	2. Add checks to validate the state of a ship before selling it. For example, verify if the ship is operational and meets the criteria for sale. This step is optional but recommended for robustness.
//
//
//Fleet.kt
//	1. Replace the manual summation logic (cargo.forEach { (_, value) -> sum += value }) with Kotlin's built-in sum function for efficiency. //done
//	2. Suggestion:  Introduce functionality to add multiple users to the fleet. Users could be represented by a list or set within the Fleet class. This feature can be implemented with lower priority.
enum class Resource(val price: Int) {
    Copper(50), Gold(200), RedStone(150), Iron(100), Lapis(250), Diamonds(300), Netherite(400),
    Oxygen(10), Food(15), Water(5), Uranium(100)
}

fun enoughFuel(
    spaceShips: List<SpaceShip>,
    planet: Planet,
    spaceshipHistory: MutableList<SpaceshipHistory>,
    fleet: Fleet
): MutableList<SpaceShip> {
    val reachedShips = mutableListOf<SpaceShip>()
    spaceShips.forEach {
        if (it.fuel > planet.fuelRequired) {
            reachedShips.add(it)
        } else {
            println("this ship couldn't reach the destination because of less fuel :( ")
            spaceshipHistory.add(SpaceshipHistory(it, "this ship lost in search of planet $planet"))
            println(it)
            fleet.ships.remove(it)
        }
    }
    return reachedShips
}

fun attackPlanet(
    planet: Planet,
    fleet: Fleet,
    spaceShips: List<SpaceShip>,
    planets: MutableList<Planet>,
    planetsHistory: MutableList<PlanetsHistory>,
    spaceshipHistory: MutableList<SpaceshipHistory>
) {

    val reachedShips = enoughFuel(spaceShips, planet, spaceshipHistory, fleet)
    val totalCrew = reachedShips.fold(0) { acc, spaceship -> acc + spaceship.crewSize }
    println("your ships reached the planet with $totalCrew size army")
    if (planet.crewRequired > totalCrew) {
        planetsHistory.add(PlanetsHistory(planet, "this planets capturing attempt was failed"))
        println("unfortunately all your ship lost because you didnt have enough soldiers ${planet.crewRequired} > $totalCrew")
        reachedShips.forEach {
            fleet.ships.remove(it)
            spaceshipHistory.add(SpaceshipHistory(it, "this spaceship lost war against planet $planet"))
        }
    } else {
        reachedShips.forEach { it.fuel -= planet.fuelRequired }
        var crewRequired = planet.crewRequired
        reachedShips.forEach {
            if (it.crewSize < crewRequired) {
                crewRequired -= it.crewSize
                it.crewSize = 0
            } else {
                it.crewSize -= crewRequired
                crewRequired = 0
            }
        }
        if (planet.cargoSize() + fleet.currentCargo() > fleet.totalCargoCapacity()) {
            println("planet looted successfully but your cargo is full buy more ships to increase cargo capacity or sell some resources")
        } else {
            planet.resources.map { (resource, amount) -> fleet.cargo[resource] = fleet.cargo[resource]!! + amount }
        }
        planets.remove(planet)
        planetsHistory.add(PlanetsHistory(planet, "you successfully captured this planet and looted its resources"))
        println("successfully looted planet")
    }
}


fun discoverPlanet(
    spaceShips: List<SpaceShip>,
    planets: MutableList<Planet>,
    fleet: Fleet,
    planetsHistory: MutableList<PlanetsHistory>,
    spaceshipHistory: MutableList<SpaceshipHistory>
) {
    val (spaceshipsWithEnoughFuel, spaceshipWithNotEnoughFuel) = spaceShips.partition { it.fuel >= 100 }
    fleet.ships.removeAll(spaceshipWithNotEnoughFuel)
    spaceshipWithNotEnoughFuel.forEach {
        println("following spaceship couldn't reach new planet  and got lost in space :( \n $it ")
        spaceshipHistory.add(SpaceshipHistory(it, "this spaceship lost during search of new planet due to low fuel"))
    }
    when (spaceshipsWithEnoughFuel.size) {
        0 -> println("all your ship got lost in space so no planets discovery")
        1 -> {
            println("one ship has enough fuel so easy level planet discovered")
            val planet = Planet(EASY, true)
            planets.add(planet)
            planetsHistory.add(PlanetsHistory(planet, "this planet got discovered"))
        }

        2 -> {
            println("two ship have enough fuel so medium level planet discovered")
            val planet = Planet(MEDIUM, true)
            planets.add(planet)
            planetsHistory.add(PlanetsHistory(planet, "this planet got discovered"))
        }

        3 -> {
            println("three ship have enough fuel so Hard level planet discovered")
            val planet = Planet(HARD, true)
            planets.add(planet)
            planetsHistory.add(PlanetsHistory(planet, "this planet got discovered"))
        }

        else -> {
            println("4 or more ship have enough fuel so Expert level planet discovered")
            val planet = Planet(EXPERT, true)
            planets.add(planet)
            planetsHistory.add(PlanetsHistory(planet, "this planet got discovered"))
        }
    }
    spaceshipsWithEnoughFuel.forEach { it.fuel -= 100 }
    println("planets discovered successfully")
}

//to check if spaceship ids are available inside a fleet or not returns list of spaceships if all spaceShipIds are valid otherwise returns empty list
fun checkSpaceShipValidity(spaceshipIds: List<Int>, fleet: Fleet): List<SpaceShip> {
    if (spaceshipIds.toSet().size != spaceshipIds.size) {
        println("cant contain duplicate spaceship ids")
        return listOf()
    }
    val spaceships = mutableListOf<SpaceShip>()
    spaceshipIds.forEach {
        val ship = fleet.ships.find { ship -> ship.id == it }
        if (ship != null) {
            spaceships.add(ship)
        }
    }
    if (spaceships.size != spaceshipIds.size) {
        println("invalid spaceship id")
        return listOf()
    }
    return spaceships
}

fun main(args: Array<String>) {
    val spaceshipHistory = mutableListOf<SpaceshipHistory>()
    val planetsHistory = mutableListOf<PlanetsHistory>()
    val shopHistory = mutableListOf<ShopHistory>()
    val upgradeHistory = mutableListOf<UpgradeHistory>()
    val inputHistory = mutableListOf<String>()
    val spaceShip = BattleShip("asta", 1500)
    val spaceShip2 = CargoShip("uno", 1500)
    val spaceShip3 = ExplorerShip("uno", 1500)
//    println(spaceShip3)
//    println(spaceShip2)
//    println(spaceShip)
//    val planet = exercises.spaceShip.Planet(EASY, false)
//    println(planet.crewRequired)
//    println(planet.fuelRequired)
//    planet.resources.map { (resource, amount) -> println("$resource $amount ") }
//    val planet1 = exercises.spaceShip.Planet(EASY, true)
//    println(planet1.crewRequired)
//    println(planet1.fuelRequired)
//    planet1.resources.map { (resource, amount) -> println("$resource $amount ") }
    println("welcome to the skyrim cli , dominate the space , conquer planets and be a rich overlord  i am your travel companion here is 1000 SpaceRupees to get you started \"help\" to get all the commands that you can use and get started by typing shop to see all the things avalable .... dont get lost in space without any resources ")
    val fleet = Fleet()
    fleet.ships.add(spaceShip)
    fleet.ships.add(spaceShip2)
    fleet.ships.add(spaceShip3)
    val shop = Shop()
    val upgrade = UpgradeStation()
    val planets = mutableListOf(Planet(EASY), Planet(EASY), Planet(EASY))
    spaceShip3.fuel = spaceShip3.maxFuel
    spaceShip.fuel = spaceShip.maxFuel
    spaceShip.crewSize = spaceShip.maxCrew
    spaceShip3.crewSize = spaceShip3.maxCrew
    println(fleet)
//    attackPlanet(planets[0],fleet, listOf(spaceShip3,spaceShip2,spaceShip),planets)
    val planetsAttackRegex = Regex("planets attack [0-9| ]+")
    val planetsDiscoverRegex = Regex("planets discover [0-9| ]+")
    val shopBuyShip = Regex("shop buy ([123])")
    val shopBuyItem = Regex("shop buy [45] [0-9]+ [0-9]+")
    val shopSellShip = Regex("shop sell [0-9]+")
    val shopSellResource = Regex("shop sell [1234567] [0-9]+")
    val upgradeShip = Regex("upgrade [0-9]+")
    val statusOxygenRegex = Regex("status oxygen")
    val repairOxygenRegex = Regex("repair oxygen-system")
    val allocateOxygenRegex = Regex("allocate oxygen [0-9]+")
    val statusFoodRegex = Regex("status food")
    val harvestFoodRegex = Regex("harvest food")
    val statusWaterRegex = Regex("status water")
    val purifyWaterRegex = Regex("purify water")
    val powerRegex = Regex("power [a-zA-Z]+ [0-9]+")
    val statusPowerRegex = Regex("status power")
    val statusEnvRegex = Regex("status environment")

    var gameTimeMinutes = 0
    timer("LifeSupportTimer", daemon = true, initialDelay = 1000L, period = 1000L) {
        gameTimeMinutes++
        
        // Oxygen Consumption
        val totalCrew = fleet.totalCrew()
        if (totalCrew > 0) {
            val allocatedOxygen = fleet.powerAllocations["oxygen"] ?: 0
            val oxygenPenalty = if (allocatedOxygen < 30) 2 else 1
            val oxygenConsumed = (totalCrew / 10).coerceAtLeast(1) * oxygenPenalty
            fleet.cargo[Resource.Oxygen] = (fleet.cargo[Resource.Oxygen] ?: 0) - oxygenConsumed
            if ((fleet.cargo[Resource.Oxygen] ?: 0) <= 0) {
                fleet.cargo[Resource.Oxygen] = 0
                println("\n[ALERT] CRITICAL OXYGEN DEPLETION! Crew is suffocating!")
                fleet.ships.forEach { it.crewSize = (it.crewSize - 1).coerceAtLeast(0) }
            }
            
            // Food Consumption
            val foodConsumed = (totalCrew / 15).coerceAtLeast(1)
            fleet.cargo[Resource.Food] = (fleet.cargo[Resource.Food] ?: 0) - foodConsumed
            if ((fleet.cargo[Resource.Food] ?: 0) <= 0) {
                fleet.cargo[Resource.Food] = 0
                println("\n[ALERT] STARVATION! Crew is starving. Morale and health dropping.")
                if (gameTimeMinutes % 5 == 0) {
                    fleet.ships.forEach { it.crewSize = (it.crewSize - 2).coerceAtLeast(0) }
                }
            }
            
            // Water Consumption
            val waterConsumed = (totalCrew / 10).coerceAtLeast(1)
            fleet.cargo[Resource.Water] = (fleet.cargo[Resource.Water] ?: 0) - waterConsumed
            if ((fleet.cargo[Resource.Water] ?: 0) <= 0) {
                fleet.cargo[Resource.Water] = 0
                println("\n[ALERT] DEHYDRATION! Crew is dehydrated. Efficiency dropping.")
                if (gameTimeMinutes % 3 == 0) {
                    fleet.ships.forEach { it.crewSize = (it.crewSize - 1).coerceAtLeast(0) }
                }
            }
            
            // Random Water Contamination Event (5% chance per minute)
            if ((1..100).random() <= 5) {
                println("\n[WARNING] Water contamination detected! Water reserves reduced by 10%.")
                val currentWater = fleet.cargo[Resource.Water] ?: 0
                fleet.cargo[Resource.Water] = (currentWater * 0.9).toInt()
            }

            // Temperature & Radiation Events (5% chance)
            if ((1..100).random() <= 5) {
                if ((1..2).random() == 1) {
                    println("\n[HAZARD] Solar Flare! Radiation levels spiking.")
                    val shieldingPower = fleet.powerAllocations["shields"] ?: 0
                    if (shieldingPower < 20) {
                        println("[WARNING] Insufficient shielding! Crew members suffering from radiation sickness.")
                        fleet.ships.forEach { it.crewSize = (it.crewSize - 3).coerceAtLeast(0) }
                        fleet.radiationLevel += 50
                    } else {
                        println("[INFO] Shields held against solar flare.")
                    }
                } else {
                    println("\n[HAZARD] Entering deep space cold zone.")
                    fleet.temperature -= 30
                    if (fleet.temperature < -20) {
                        println("[WARNING] Freezing temperatures! Crew morale dropping and systems failing.")
                        fleet.cargo[Resource.Food] = (fleet.cargo[Resource.Food] ?: 0) - 10
                    }
                }
            } else {
                // Normalize temp and radiation slowly
                if (fleet.temperature < 20) fleet.temperature += 5
                if (fleet.temperature > 20) fleet.temperature -= 5
                if (fleet.radiationLevel > 0) fleet.radiationLevel = (fleet.radiationLevel - 5).coerceAtLeast(0)
            }
        }
    }
    gameloop@ while (true) {
        val inputWithWhiteSpaces = readLine()
        if (inputWithWhiteSpaces == null) {
            continue
        }
        val input = inputWithWhiteSpaces.trim()
        inputHistory.add(input)
        if (input.split(" ").size == 1) {
            when (input.split(" ")[0]) {
                "status" -> println(fleet)
                "shop" -> println(shop)
                "planets" -> {
                    val planetsDetails = StringBuilder()
                    planets.forEach { planetsDetails.append("$it\n") }
                    println(planetsDetails)
                    println(
                        """
                            to attack any planet : 
                            planets attack [PlanetId] [ship1Id] [ship2Id] [ship3Id] ...
                            to discover new planets : (number of ships allocated for discovery defines difficulty of planets 1 for easy , 2 for medium and so on ... each ship has to have atleast 100 fuel for discovering the planets otherwise they will get lost in space)
                            planets discover [ship1Id] [ship2Id] [ship3Id]
                        """.trimIndent()
                    )
                }

                "upgrade" -> {
                    println(upgrade)
                }

                "history" -> {
                    println("spaceship history")
                    println(spaceshipHistory)
                    println("planets history")
                    println(planetsHistory)
                    println("shop history")
                    println(shopHistory)
                    println("upgrade history")
                    println(upgradeHistory)
                    println("input history")
                    println(inputHistory)
                }

                "history-fleet" -> {
                    val mixedList: List<History> = planetsHistory + spaceshipHistory + shopHistory + upgradeHistory
                    println(mixedList.sortedBy { it.timestamp })
                }

                "help" -> println(
                    """
                        get started by viewing 
                        your status - > status
                        things you can buy and sell -> shop
                        planets discovered and instructions on attacking them -> planets
                        to upgrade spaceship start by using -> upgrade
                        to view history -> history
                        to view fleet's history - > history-fleet
                    """.trimIndent()
                )

                else -> println("write \"help\" to get started ")
            }
        } else {
            when {
                upgradeShip.containsMatchIn(input) -> {
                    val shipId = input.split(" ")[1].toInt()
                    val ship = fleet.ships.find { it.id == shipId }
                    if (ship != null) {
                        if (upgrade.upgradeShip(ship, fleet, upgradeHistory)) {
                            println("upgrade done successfully")
                        } else {
                            println("upgrade failed")
                        }
                    } else {
                        println("invalid ship id")
                    }
                }

                statusOxygenRegex.containsMatchIn(input) -> {
                    println("Oxygen level: ${fleet.cargo[Resource.Oxygen]}")
                    val totalCrew = fleet.totalCrew()
                    val oxygenConsumed = (totalCrew / 10).coerceAtLeast(1)
                    println("Oxygen Consumption Rate: $oxygenConsumed units per minute")
                }

                repairOxygenRegex.containsMatchIn(input) -> {
                    if (fleet.money >= 100) {
                        fleet.money -= 100
                        println("Oxygen system repaired. (Cost: 100 Space Rupees)")
                    } else {
                        println("Not enough money to repair oxygen system. (Cost: 100 Space Rupees)")
                    }
                }

                allocateOxygenRegex.containsMatchIn(input) -> {
                    val amount = input.split(" ")[2].toInt()
                    println("Allocated $amount emergency oxygen reserves.")
                    fleet.cargo[Resource.Oxygen] = (fleet.cargo[Resource.Oxygen] ?: 0) + amount
                }

                statusFoodRegex.containsMatchIn(input) -> {
                    println("Food level: ${fleet.cargo[Resource.Food]}")
                    val totalCrew = fleet.totalCrew()
                    val foodConsumed = (totalCrew / 15).coerceAtLeast(1)
                    println("Food Consumption Rate: $foodConsumed units per minute")
                }

                harvestFoodRegex.containsMatchIn(input) -> {
                    println("Attempting to harvest alien food or hydroponics...")
                    val gathered = (10..50).random()
                    fleet.cargo[Resource.Food] = (fleet.cargo[Resource.Food] ?: 0) + gathered
                    println("Harvested $gathered units of food.")
                }

                statusWaterRegex.containsMatchIn(input) -> {
                    println("Water level: ${fleet.cargo[Resource.Water]}")
                    val totalCrew = fleet.totalCrew()
                    val waterConsumed = (totalCrew / 10).coerceAtLeast(1)
                    println("Water Consumption Rate: $waterConsumed units per minute")
                }

                purifyWaterRegex.containsMatchIn(input) -> {
                    println("Purifying water... Uses power (Uranium) to convert Ice or contaminated water.")
                    if ((fleet.cargo[Resource.Uranium] ?: 0) >= 1) {
                        fleet.cargo[Resource.Uranium] = (fleet.cargo[Resource.Uranium] ?: 0) - 1
                        val purified = (50..100).random()
                        fleet.cargo[Resource.Water] = (fleet.cargo[Resource.Water] ?: 0) + purified
                        println("Successfully purified $purified units of water (Cost: 1 Uranium).")
                    } else {
                        println("Not enough power/Uranium to run purification. Try buying Uranium in the shop (id 7?) Wait, Uranium is not in shop. Try capturing a planet or adding Uranium.")
                    }
                }

                statusPowerRegex.containsMatchIn(input) -> {
                    println("Reactor Output: ${fleet.powerReactorOutput}")
                    println("Power Allocations:")
                    fleet.powerAllocations.forEach { (system, amount) ->
                        println(" - $system: $amount")
                    }
                    val totalAllocated = fleet.powerAllocations.values.sum()
                    println("Total Allocated: $totalAllocated / ${fleet.powerReactorOutput}")
                    if (totalAllocated > fleet.powerReactorOutput) {
                        println("[WARNING] Power deficit! Systems may fail.")
                    }
                }

                statusEnvRegex.containsMatchIn(input) -> {
                    println("Fleet Environment Status:")
                    println("Temperature: ${fleet.temperature}°C")
                    println("Radiation Level: ${fleet.radiationLevel} mSv")
                }

                powerRegex.containsMatchIn(input) -> {
                    val parts = input.split(" ")
                    val system = parts[1]
                    val amount = parts[2].toInt()
                    
                    val currentTotal = fleet.powerAllocations.filterKeys { it != system }.values.sum()
                    if (currentTotal + amount > fleet.powerReactorOutput) {
                        println("Cannot allocate $amount to $system. Reactor maximum output is ${fleet.powerReactorOutput} (Current used: $currentTotal).")
                    } else {
                        fleet.powerAllocations[system] = amount
                        println("Allocated $amount power to $system.")
                    }
                }

                planetsAttackRegex.containsMatchIn(input) -> {
                    val planet = planets.find { it.id == input.split(" ")[2].toInt() }
                    if (planet != null) {
                        val spaceshipIds = input.split(" ").toMutableList().drop(3).map { it.toInt() }
                        val spaceships = checkSpaceShipValidity(spaceshipIds, fleet)
                        if (spaceships.size == 0) {
                            continue
                        }
                        attackPlanet(planet, fleet, spaceships, planets, planetsHistory, spaceshipHistory)
                    } else {
                        println("wrong planet Id")
                    }
                }

                planetsDiscoverRegex.containsMatchIn(input) -> {
                    val spaceshipIds = input.split(" ").toMutableList().drop(2).map { it.toInt() }
                    val spaceships = checkSpaceShipValidity(spaceshipIds, fleet)
                    if (spaceships.size == 0) {
                        continue
                    }
                    discoverPlanet(spaceships, planets, fleet, planetsHistory, spaceshipHistory)
                }

                shopBuyItem.containsMatchIn(input) -> {
                    val (_, _, itemId, unit, shipId) = input.split(" ")
                    val ship = fleet.ships.find { it.id == shipId.toInt() }
                    if (ship != null) {
                        when (itemId.toInt()) {
                            4 -> if (shop.buyFuelOrCrew(ship, unit.toInt(), fleet, 4)) {
                                shopHistory.add(ShopHistory("you bought fuel for $ship of $unit amount"))
                                println("item bought successfully")
                            } else {
                                shopHistory.add(ShopHistory("you failed to buy fuel for $ship of $unit amount"))
                                println("unit more than max capacity or dont have enough money")
                            }

                            5 -> if (shop.buyFuelOrCrew(ship, unit.toInt(), fleet, 5)) {
                                shopHistory.add(ShopHistory("you bought crew for $ship of $unit amount"))
                                println("item bought successfully")
                            } else {
                                shopHistory.add(ShopHistory("you failed to buy crew for $ship of $unit amount"))
                                println("unit more than max capacity or dont have enough money")
                            }
                        }
                    } else {
                        println("invalid ship id")
                    }

                }

                shopBuyShip.containsMatchIn(input) -> {
                    when (input.split(" ")[2].toInt()) {
                        1 -> if (shop.buyShip(
                                BattleShip("dummyBattleShip", 500),
                                fleet,
                                shopHistory,
                                spaceshipHistory
                            )
                        ) println("ship bought successfully") else println("you dont have enough money")

                        2 -> if (shop.buyShip(
                                CargoShip("dummyCargoShip", 500),
                                fleet,
                                shopHistory,
                                spaceshipHistory
                            )
                        ) println("ship bought successfully") else println("you dont have enough money")

                        3 -> if (shop.buyShip(
                                ExplorerShip("dummyExplorerShip", 500),
                                fleet,
                                shopHistory,
                                spaceshipHistory
                            )
                        ) println("ship bought successfully") else println("you dont have enough money")
                    }
                }
                //TODO could reduce this code size by adding just single map of ids to resources
                shopSellResource.containsMatchIn(input) -> {
                    val amount = input.split(" ")[3].toInt()
                    when (input.split(" ")[2].toInt()) {
                        1 -> if (shop.sellResource(
                                Copper,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        2 -> if (shop.sellResource(
                                Iron,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        3 -> if (shop.sellResource(
                                RedStone,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        4 -> if (shop.sellResource(
                                Gold,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        5 -> if (shop.sellResource(
                                Lapis,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        6 -> if (shop.sellResource(
                                Diamonds,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")

                        7 -> if (shop.sellResource(
                                Netherite,
                                amount,
                                fleet,
                                shopHistory
                            )
                        ) println("resource sold successfully") else println("you dont have enough resource in your fleet")
                    }
                }

                shopSellShip.containsMatchIn(input) -> {

                    val ship = fleet.ships.find { input.split(" ")[2].toInt() == it.id }
                    if (ship != null) {
                        shop.sellShip(ship, fleet, shopHistory, spaceshipHistory)
                        fleet.ships.remove(ship)
                        println("ship sold successfully")
                    } else {
                        println("invalid ship id")
                    }
                }

                else -> println("invalid input write \"help\" to get started")
            }
        }
    }
}
