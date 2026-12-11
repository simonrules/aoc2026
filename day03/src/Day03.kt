import java.io.File

data class Point2D(val x: Int, val y: Int)

class Day03(input: List<String>) {
    val trees = buildSet {
        input.forEachIndexed { y, row ->
            row.forEachIndexed { x, c -> if (c == '#') add(Point2D(x, y)) }
        }
    }

    private fun isSquare(x: Int, y: Int, size: Int): Boolean {
        return isRotatedSquare(x, y, size, 0)
    }

    private fun isRotatedSquare(x: Int, y: Int, size: Int, rotation: Int): Boolean {
        val a = Point2D(x + rotation, y)
        val b = Point2D(x + size, y + rotation)
        val c = Point2D(x + size - rotation, y + size)
        val d = Point2D(x, y + size - rotation)
        return (a in trees && b in trees && c in trees && d in trees)
    }

    fun part1(): Int {
        var size = trees.maxOf { it.x }
        var offset = 0
        var squares = 0

        while (size > 0) {
            for (i in 0..offset) {
                for (j in 0..offset) {
                    if (isSquare(j, i, size)) {
                        squares++
                    }
                }
            }

            size--
            offset++
        }

        return squares
    }

    fun part2(): Int {
        var size = trees.maxOf { it.x }
        var offset = 0
        var squares = 0

        while (size > 0) {
            for (i in 0..offset) {
                for (j in 0..offset) {
                    for (r in 0 until size) {
                        if (isRotatedSquare(j, i, size, r)) {
                            squares++
                        }
                    }
                }
            }

            size--
            offset++
        }

        return squares
    }
}
fun main() {
    val aoc = Day03(File("day03/input.txt").readLines())
    println(aoc.part1())
    println(aoc.part2())
}
