package org.example.aoc.year2026.day02

import kotlin.test.assertEquals
import org.example.common.InputReader
import org.junit.jupiter.api.Test

class Year2026Day02Test {

    private val lines = InputReader().readTestInput("2026", "02")
    private val year2026Day02 = Year2026Day02()

    @Test
    fun part1Test() {
        assertEquals(11, year2026Day02.part1(listOf("roygbv")))
        assertEquals(30, year2026Day02.part1(listOf("vbgyor")))
        assertEquals(35, year2026Day02.part1(listOf("vvvvvv")))
    }

    @Test
    fun part2Test() {
        assertEquals(32, year2026Day02.part2(listOf("rybryb")))
        assertEquals(33, year2026Day02.part2(listOf("vrvbvg")))
        assertEquals(55, year2026Day02.part2(listOf("groovyyoyo")))
        assertEquals(103, year2026Day02.part2(listOf("roygbvroygbvroygbv")))
    }
}
