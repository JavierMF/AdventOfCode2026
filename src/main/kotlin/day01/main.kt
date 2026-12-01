package day01

// https://adventofcode.com/2026/day/1

import DayChallenge
import getNonBlankFileLines

fun main() = Day01Challenge.run()

object Day01Challenge: DayChallenge(
    day = "01",
    part1SampleResult = 186276,
    part2SampleResult = 193050
) {

    override fun runPart1(filePath: String): Long =
        getOrderedCounts(filePath)
            .reversed()
            .take(3)
            .map { it.first }
            .fold(1L) { acc, value -> acc * value }

    override fun runPart2(filePath: String): Long  =
        getOrderedCounts(filePath)
            .take(3)
            .map { it.first }
            .fold(1L) { acc, value -> acc * value }

    private fun getOrderedCounts(filePath: String): List<Pair<Long, Int>> =
        getNonBlankFileLines(filePath)
            .map { it.toLong() }
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedBy { (_, count) -> count }
}
