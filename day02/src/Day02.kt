import java.io.File

class Day02(file: String) {
    private val sequence = "roygbvroygbv"
    private val line = File(file).readLines().first()
    private val step = mutableMapOf<String, Int>()

    init {
        // pre-processing step: determine distances from any colour to another
        for (index1 in 0 until 6) {
            val c1 = sequence[index1]
            for (index2 in index1 + 1 until index1 + 6) {
                val c2 = sequence[index2]
                step["$c1$c2"] = index2 - index1
            }
            step["$c1$c1"] = 6
        }
    }

    fun part1(): Int {
        var current = 'r'
        var distance = 0

        for (next in line) {
            distance += step["$current$next"]!!
            current = next
        }

        return distance
    }

    fun part2(): Int {
        var current = 'r'
        var remaining = line
        var distance = 0

        // given rybryb
        // sort by highest value first
        // r(6), r(6), b(4), b(6), y(4), y(6)

        while (remaining.isNotEmpty()) {
            // get largest distance from current to each letter in remaining
            val distances = remaining.map { c -> step["$current$c"]!! }
            // find the largest distance, and get its index
            val largest = distances.max()
            val indexOfLargest = distances.indexOf(largest)
            // update the current colour, then remove it from the remaining letters
            current = remaining[indexOfLargest]
            remaining = remaining.removeRange(indexOfLargest, indexOfLargest + 1)
            distance += largest
        }

        return distance
    }
}

fun main() {
    val aoc = Day02("day02/input.txt")
    println(aoc.part1())
    println(aoc.part2())
}