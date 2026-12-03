package org.example.aoc.year2026.day02

import org.example.common.InputReader

fun main() {
    val lines = InputReader().readInput("2026", "02")
    val year2026Day02 = Year2026Day02()
    println(year2026Day02.part1(lines))
    println(year2026Day02.part2(lines))
}

class Year2026Day02 {
    fun part1(lines: List<String>): Int {
        require(lines.size == 1)
        val wc = WaypointCalculator(0, 6)
        lines[0].map { wayPointAToI(it) }.forEach { wc.advance(it) }
        return wc.travelled
    }

    fun part2(lines: List<String>): Int {
        require(lines.size == 1)
        val eachCount = lines[0].map { wayPointAToI(it) }.groupingBy { it }.eachCount()
        val wc = WaypointCalculator(0, 6)
        repeat(eachCount.getOrDefault(0, 0)) { wc.advance(0) }
        repeat(eachCount.getOrDefault(5, 0)) { wc.advance(5) }
        repeat(eachCount.getOrDefault(4, 0)) { wc.advance(4) }
        repeat(eachCount.getOrDefault(3, 0)) { wc.advance(3) }
        repeat(eachCount.getOrDefault(2, 0)) { wc.advance(2) }
        repeat(eachCount.getOrDefault(1, 0)) { wc.advance(1) }
        return wc.travelled
    }

    fun wayPointAToI(a: Char): Int {
        return when (a) {
            'r' -> 0
            'o' -> 1
            'y' -> 2
            'g' -> 3
            'b' -> 4
            'v' -> 5
            else -> throw IllegalArgumentException("Invalid waypoint $a")
        }
    }

    private class WaypointCalculator(
      initialPosition: Int,
      private val totalWaypoints: Int,
    ) {
        private var current = initialPosition
        var travelled = 0
            private set

        fun advance(next: Int) {
            travelled +=
              if (current < next) {
                  next - current
              } else {
                  (totalWaypoints + next) - current
              }
            current = next
        }
    }
}
