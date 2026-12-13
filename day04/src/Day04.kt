import java.io.File

class Day04(val input: List<String>) {
    private val options = "roygbv"

    private fun findMinimum(barcode: String): Int {
        for (i in 1 until barcode.length) {
            val substring = barcode.subSequence(0, i)
            val repeats = barcode.length / substring.length + 1
            val compare = substring.repeat(repeats).subSequence(0, barcode.length)
            if (barcode == compare) {
                return substring.length
            }
        }

        return barcode.length
    }

    private fun generatePossibilities(barcode: String): List<String> {
        val unknowns = barcode.count { it == '?' }
        if (unknowns == 0) {
            return listOf(barcode)
        }

        var totalPossibilities = 1
        repeat(unknowns) {
            totalPossibilities *= options.length
        }

        val possibilities = mutableListOf<String>()

        // keep track of indexes where the possibilities go
        val indexes = barcode.indices.filter { barcode[it] == '?' }

        // keep a counter for all possibilities
        val counter = IntArray(unknowns)
        for (i in 0 until unknowns) {
            counter[i] = 0
        }

        val charArray = barcode.toCharArray()

        repeat(totalPossibilities) {
            for (j in 0 until unknowns) {
                charArray[indexes[j]] = options[counter[j]]
            }
            possibilities.add(charArray.joinToString(""))

            counter[0]++
            for (j in 0 until unknowns) {
                if (counter[j] >= 6) {
                    counter[j] = 0
                    if (j < unknowns - 1) {
                        counter[j + 1]++
                    }
                }
            }
        }

        return possibilities
    }

    fun part1Slow(): Int {
        var count = 0

        input.forEach { barcode ->
            if (barcode.count { it == '?' } >= barcode.length - 1) {
                // for 0 or 1 known numbers, one instruction is sufficient
                count += 1
            } else {
                val list = generatePossibilities(barcode)
                var minimum = barcode.length
                list.forEach {
                    val min = findMinimum(it)
                    if (min < minimum) {
                        minimum = min
                    }
                }
                count += minimum
            }
        }

        return count
    }

    private fun sameCharacter(s: String): Boolean = s.all { it == s[0] }

    private fun check(s: String, step: Int): Boolean {
        for (offset in 0 until step) {
            val all = s.filterIndexed { index, _ -> index % step == offset }
            val colours = all.filter { it != '?' }
            if (!sameCharacter(colours)) {
                return false
            }
        }

        return true
    }

    private fun checkAll(s: String): Int {
        for (step in 1 until s.length) {
            if (check(s, step)) {
                return step
            }
        }
        return s.length
    }

    fun part1(): Int {
        var count = 0

        input.forEach { count += checkAll(it) }

        return count
    }

    fun part2(): Int {
        val line = input.joinToString("")
        return checkAll(line)
    }
}

fun main() {
    val aoc = Day04(File("day04/input.txt").readLines())
    println(aoc.part1())
    println(aoc.part2())
}
