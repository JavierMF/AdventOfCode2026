package day02

// https://adventofcode.com/2026/day/2

import DayChallenge
import getNonBlankFileLines

fun main() = Day02Challenge.run()

object Day02Challenge: DayChallenge(
    day = "02",
    part1SampleResult = 16,
    part2SampleResult = 32
) {
    const val colors = "roygbv"

    override fun runPart1(filePath: String): Long {
        val firstLine: String = getNonBlankFileLines(filePath)
            .first()

        val result = "r$firstLine"
            .zipWithNext()
            .sumOf { (first, second) -> distanceBetween(first, second) }

        return result.toLong()
    }

    override fun runPart2(filePath: String): Long {
        val firstLine: String = getNonBlankFileLines(filePath)
            .first()

        var current = 'r'
        var pendingColors = firstLine
        var currentDistance = 0L

        while (pendingColors.isNotEmpty()) {
            val longDistanceCandidates: List<Char> = current.longDistanceCandidates()
            for (candidate in longDistanceCandidates)
            {
                val candidateIndex = pendingColors.indexOf(candidate)
                if (candidateIndex != -1) {
                    currentDistance += distanceBetween(current, candidate)
                    pendingColors = pendingColors.removeRange(candidateIndex, candidateIndex + 1)
                    current = candidate
                    break
                }
            }
        }

        return currentDistance
    }

    fun distanceBetween(first: Char, second: Char): Int {
        val firstIndex = colors.indexOf(first)
        val secondIndex = colors.indexOf(second)
        val basicDistance = secondIndex - firstIndex

        return if (basicDistance > 0 ) basicDistance else (basicDistance + 6)
    }

    private fun Char.longDistanceCandidates(): List<Char> {
        val indexOfThis = colors.indexOf(this)
        return (0..6).map { ((indexOfThis - it)+6) % 6 }.map { colors[it] }
    }
}

