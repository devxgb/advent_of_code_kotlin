package org.example.aoc.year2026.day01

import kotlin.test.assertEquals
import org.example.common.InputReader
import org.junit.jupiter.api.Test

class Year2026Day01Test {

    private val lines = InputReader().readTestInput("2026", "01")
    private val year2026Day01 = Year2026Day01()

    @Test
    fun part1Test() {
        assertEquals(186276, year2026Day01.part1(lines))
    }

    @Test
    fun part2Test() {
        assertEquals(193050, year2026Day01.part2(lines))
    }
}
