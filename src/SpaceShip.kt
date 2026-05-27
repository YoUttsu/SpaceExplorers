var spaceShipIndex = 0

abstract class SpaceShip(
    open val name: String,
    open val cost: Int = config.spaceShipConfig["BasicSpaceShipCost"] ?: 500,
    open val id: Int = spaceShipIndex++,
    open var level: Int = 0,
    open var fuel: Int = config.basicRandomValues(),
    open var crewSize: Int = config.basicRandomValues(),
    open var maxFuel: Int = config.spaceShipConfig["BasicMaxFuel"] ?: 100,
    open var maxCrew: Int = config.spaceShipConfig["BasicMaxCrew"] ?: 100,
    open var maxCargo: Int = config.spaceShipConfig["BasicMaxCargo"] ?: 100
)

data class ExplorerShip(
    override val name: String,
    override val cost: Int = config.spaceShipConfig["BasicSpaceShipCost"] ?: 500,
    override val id: Int = spaceShipIndex++,
    override var level: Int = 0,
    override var fuel: Int = config.basicRandomValues() + config.shipSpecificRandomValue(),
    override var crewSize: Int = config.basicRandomValues(),
    override var maxFuel: Int = (config.spaceShipConfig["BasicMaxFuel"] ?: 100) + config.extraMaxValue(cost),
    override var maxCrew: Int = config.spaceShipConfig["BasicMaxCrew"] ?: 100,
    override var maxCargo: Int = config.spaceShipConfig["BasicMaxCargo"] ?: 100
) : SpaceShip(
    name, cost, id, level, fuel, crewSize, maxFuel, maxCrew, maxCargo
)

data class CargoShip(
    override val name: String,
    override val cost: Int = config.spaceShipConfig["BasicSpaceShipCost"] ?: 500,
    override val id: Int = spaceShipIndex++,
    override var level: Int = 0,
    override var fuel: Int = config.basicRandomValues(),
    override var crewSize: Int = config.basicRandomValues(),
    override var maxFuel: Int = config.spaceShipConfig["BasicMaxFuel"] ?: 100,
    override var maxCrew: Int = config.spaceShipConfig["BasicMaxCrew"] ?: 100,
    override var maxCargo: Int = (config.spaceShipConfig["BasicMaxCargo"] ?: 100) + config.extraMaxValue(cost)
) : SpaceShip(
    name, cost, id, level, fuel, crewSize, maxFuel, maxCrew, maxCargo
)

data class BattleShip(
    override val name: String,
    override val cost: Int = config.spaceShipConfig["BasicSpaceShipCost"] ?: 500,
    override val id: Int = spaceShipIndex++,
    override var level: Int = 0,
    override var fuel: Int = config.basicRandomValues(),
    override var crewSize: Int = config.basicRandomValues() + config.shipSpecificRandomValue(),
    override var maxFuel: Int = config.spaceShipConfig["BasicMaxFuel"] ?: 100,
    override var maxCrew: Int = (config.spaceShipConfig["BasicMaxCrew"] ?: 100) + config.extraMaxValue(cost),
    override var maxCargo: Int = config.spaceShipConfig["BasicMaxCargo"] ?: 100
) : SpaceShip(
    name, cost, id, level, fuel, crewSize, maxFuel, maxCrew, maxCargo
)

