package exercises.spaceShip

import Resource
import Resource.*
import exercises.spaceShip.Difficulty.*

var planetIndex = 0

data class Planet(
    private val difficulty: Difficulty,
    private val isHostile: Boolean = true,
    val id: Int = planetIndex++,
    val resources: Map<Resource, Int> = generateResources(difficulty),
    val crewRequired: Int = if (isHostile) generateCrewOrFuelRequired(difficulty) else 0,
    val fuelRequired: Int = generateCrewOrFuelRequired(difficulty)
) {
    fun cargoSize(): Int {
        var sum = 0
        resources.forEach { (_, amount) -> sum += amount }
        return sum
    }
}

enum class Difficulty {
    EASY, MEDIUM, HARD, EXPERT
}

fun generateCrewOrFuelRequired(difficulty: Difficulty): Int =
    when (difficulty) {
        EASY ->
            (50..100).random()

        MEDIUM ->
            (100..150).random()

        HARD ->
            (150..200).random()

        EXPERT ->
            (200..300).random()
    }

fun generateResources(difficulty: Difficulty): Map<Resource, Int> = when (difficulty) {
    EASY ->
        mapOf(Copper to (1..10).random(), Iron to (1..5).random(), RedStone to (1..2).random())

    MEDIUM ->
        mapOf(Iron to (1..10).random(), RedStone to (1..5).random(), Gold to (1..2).random())

    HARD ->
        mapOf(Gold to (1..10).random(), Lapis to (1..5).random(), Diamonds to (1..2).random())

    EXPERT ->
        mapOf(Lapis to (1..10).random(), Diamonds to (1..5).random(), Netherite to (1..2).random())
}
