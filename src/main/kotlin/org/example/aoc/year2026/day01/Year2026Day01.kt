package org.example.aoc.year2026.day01

import org.example.common.InputReader

fun main() {
    val lines = InputReader().readInput("2026", "01")
    val year2026Day01 = Year2026Day01()
    println(year2026Day01.part1(lines))
    println(year2026Day01.part2(lines))
}

class Year2026Day01 {
    fun part1(lines: List<String>): Int {
        val frequencySorted = lines.map { it.toInt() }.groupingBy { it }.eachCount().entries.sortedByDescending { (each, count) -> count }.map { (each, count) -> each }
        require(frequencySorted.size >= 3)
        return frequencySorted[0] * frequencySorted[1] * frequencySorted[2]
    }

    fun part2(lines: List<String>): Int {
        val frequencySorted = lines.map { it.toInt() }.groupingBy { it }.eachCount().entries.sortedBy { (each, count) -> count }.map { (each, count) -> each }
        require(frequencySorted.size >= 3)
        return frequencySorted[0] * frequencySorted[1] * frequencySorted[2]
    }
}
