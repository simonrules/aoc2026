import java.io.File

class Day01(file: String) {
    val lines = File(file).readLines()

    private fun frequency(): List<MutableMap.MutableEntry<Int, Int>> {
        val frequencyMap = mutableMapOf<Int, Int>()
        lines.forEach { line ->
            val id = line.toInt()
            if (frequencyMap.containsKey(id)) {
                frequencyMap[id] = frequencyMap[id]!! + 1
            } else {
                frequencyMap[id] = 1
            }
        }

        return frequencyMap.entries.sortedBy { it.value }
    }

    fun part1(): Int {
        val e = frequency().reversed()
        return e[0].key * e[1].key * e[2].key
    }

    fun part2(): Int {
        val e = frequency()
        return e[0].key * e[1].key * e[2].key
    }
}

fun main() {
    val aoc = Day01("day01/input.txt")
    println(aoc.part1())
    println(aoc.part2())
}
