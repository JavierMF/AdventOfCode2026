package day03

// https://adventofcode.com/2026/day/3

import Coords
import DayChallenge
import Grid
import elementPairs
import getNonBlankFileLines
import toCells

fun main() = Day03Challenge.run()

object Day03Challenge: DayChallenge(
    day = "03",
    part1SampleResult = 5,
    part2SampleResult = 6
) {

    override fun runPart1(filePath: String): Long {
        val forest = Grid(getNonBlankFileLines(filePath).toCells())

        return forest.cells.sumOf { referenceCell ->
            val candidates = forest.cellsInRow(referenceCell.coords.y)
                .filterNot { it == referenceCell || it.coords.x < referenceCell.coords.x }
            candidates.count { candidate -> forest.existsSquareWith(referenceCell.coords, candidate.coords) }
        }.toLong()
    }

    fun Grid.existsSquareWith(reference: Coords, candidate: Coords): Boolean {
        val distance = candidate.x - reference.x
        val belowReferenceCoords = Coords(reference.x, reference.y + distance )
        val belowCandidateCoords = Coords(candidate.x, candidate.y + distance )
        return this.hasCellInCoords(belowReferenceCoords) && this.hasCellInCoords(belowCandidateCoords)
    }

    override fun runPart2(filePath: String): Long {
        val forest = Grid(getNonBlankFileLines(filePath).toCells())

        val squareSidesFound = forest.cells.map { it.coords }
            .elementPairs()
            .sumOf { (first, second) -> forest.countSquaresWithSide(first, second) }

        return squareSidesFound / 4L
    }

    private fun Grid.countSquaresWithSide(first: Coords, second: Coords): Int {
        val sideX = second.x - first.x
        val sideY = second.y - first.y
        return listOf(Coords(-sideY, sideX), Coords(sideY, -sideX))
            .count { perpendicular ->
                hasCellInCoords(first + perpendicular) && hasCellInCoords(second + perpendicular)
            }
    }

    private operator fun Coords.plus(other: Coords) = Coords(x + other.x, y + other.y)
}
