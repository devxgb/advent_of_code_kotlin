package org.example.aoc.year2026.day03

import kotlin.math.min
import org.example.common.InputReader

fun main() {
    val lines = InputReader().readInput("2026", "03")
    val year2026Day03 = Year2026Day03()
    println(year2026Day03.part1(lines))
    println(year2026Day03.part2(lines))
}

class Year2026Day03 {
    fun part1(lines: List<String>): Int {
        val grid =
          Grid(
            lines.map { line ->
                require(line.isNotBlank())
                line.map { char ->
                    when (char) {
                        '.' -> false
                        '#' -> true
                        else -> throw IllegalArgumentException()
                    }
                }
            },
          )
        return grid.countSquare()
    }

    fun part2(lines: List<String>): Int {
        val grid =
          Grid(
            lines.map { line ->
                require(line.isNotBlank())
                line.map { char ->
                    when (char) {
                        '.' -> false
                        '#' -> true
                        else -> throw IllegalArgumentException()
                    }
                }
            },
          )
        return grid.countAnySquare()
    }

    private companion object {
        private data class Position(val row: Int, val column: Int)

        private infix fun Int.x(col: Int) = Position(this, col)
    }

    private class Grid(
      private val grid: List<List<Boolean>>,
    ) {
        private val rowCount = grid.size
        private val columnCount = grid[0].size

        init {
            require(rowCount == columnCount)
        }

        operator fun get(position: Position): Boolean = grid[position.row][position.column]

        private fun Position.isInBound(): Boolean = (row in 0..<rowCount) && (column in 0..<columnCount)

        fun countSquare(): Int {
            var count = 0
            for (row in 0..rowCount - 2) {
                for (column1 in 0..columnCount - 2) {
                    val maxSideLength = min(rowCount - 1 - row, columnCount - 1 - column1)
                    val maxColumn2 = column1 + maxSideLength
                    val topLeft = row x column1
                    if (this[topLeft]) {
                        for (column2 in column1 + 1..maxColumn2) {
                            val topRight = row x column2
                            if (this[topRight]) {
                                if (isSquare(topLeft, topRight)) {
                                    count++
                                }
                            }
                        }
                    }
                }
            }
            return count
        }

        fun countAnySquare(): Int {
            var count = 0
            for (row1 in 0..rowCount - 2) {
                for (column1 in 0..columnCount - 2) {
                    val pos1 = row1 x column1
                    if (this[pos1]) {
                        for (row2 in row1..<rowCount) {
                            for (column2 in column1 + 1..<columnCount) {
                                val pos2 = row2 x column2
                                if (this[pos2]) {
                                    val (pos3, pos4) = getOtherTwoCorner(pos1, pos2)
                                    if (pos3.isInBound() && pos4.isInBound()) {
                                        if (isSquare(pos1, pos2, pos3, pos4)) {
                                            count++
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return count
        }

        fun isSquare(topLeft: Position, topRight: Position): Boolean {
            val (bottomLeft, bottomRight) = getBottoms(topLeft, topRight)
            return isSquare(topLeft, topRight, bottomLeft, bottomRight)
        }

        fun isSquare(topLeft: Position, topRight: Position, bottomLeft: Position, bottomRight: Position): Boolean =
          this[topLeft] && this[topRight] && this[bottomLeft] && this[bottomRight]

        private fun getBottoms(topLeft: Position, topRight: Position): Pair<Position, Position> {
            require(topRight != topLeft)
            require(topRight.row == topLeft.row)
            require(topRight.column > topLeft.column)
            val sideLength = topRight.column - topLeft.column
            return Position(topLeft.row + sideLength, topLeft.column) to Position(topRight.row + sideLength, topRight.column)
        }

        private fun getOtherTwoCorner(pos1: Position, pos2: Position): Pair<Position, Position> {
            /*
             * . 1 . . .
             * . . . . 2
             * . . . . .
             * 4 . . . .
             * . . . 3 .
             * */
            require(pos1.row <= pos2.row)
            require(pos1.column < pos2.column)
            val rowDiff = pos2.row - pos1.row
            val columnDiff = pos2.column - pos1.column
            val pos3 = Position(pos2.row + columnDiff, pos2.column - rowDiff)
            val pos4 = Position(pos1.row + columnDiff, pos1.column - rowDiff)
            return pos3 to pos4
        }
    }
}
