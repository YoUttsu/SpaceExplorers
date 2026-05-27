class Config {

    val spaceShipConfig = mapOf(
        "BasicMaxFuel" to 100,
        "BasicMaxCargo" to 100,
        "BasicMaxCrew" to 100,
        "BasicSpaceShipCost" to 500

    )

    fun extraMaxValue(cost: Int): Int {
        return 100 + (cost / 100)
    }

    fun basicRandomValues(): Int {
        return (1..100).random()
    }

    fun shipSpecificRandomValue(): Int {
        return (1..100).random()
    }
}

val config = Config()


