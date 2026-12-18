import java.io.File

class Day05(input: String) {
    private val buttons = input.trim().split(" ")

    // [A]: When pressed, appends A to the displayed value.
    private fun appendA(value: Int, a: Int): Int = value * 10 + a
    // [*A]: When pressed, multiplies the displayed value by A.
    private fun multiplyA(value: Int, a: Int): Int = value * a
    // [/A]: When pressed, divides the displayed value by A, rounded down.
    private fun divideA(value: Int, a: Int): Int = value / a
    // [A->B]: When pressed, replaces all instances of A in the displayed value with B.
    private fun aToB(value: Int, a: Int, b: Int): Int {
        val valueStr = value.toString()
        val aStr = a.toString()
        val bStr = b.toString()
        return valueStr.replace(aStr[0], bStr[0]).toInt()
    }
    // [oct]: When pressed, replaces the displayed value with the digits of its octal representation.
    private fun octal(value: Int): Int {
        var decimal = value
        var position = 1
        var oct = 0
        while (decimal > 0) {
            oct += (decimal % 8) * position
            position *= 10
            decimal /= 8
        }
        return oct
    }
    // [bksp]: When pressed, removes the rightmost digit of the displayed value.
    private fun backspace(value: Int): Int = value / 10

    private fun pressButton(value: Int, b: String): Int {
        if (b == "[oct]") {
            return octal(value)
        } else if (b == "[bksp]") {
            return backspace(value)
        } else if (b[1] == '*') {
            return multiplyA(value, b.substring(2, b.length - 1).toInt())
        } else if (b[1] == '/') {
            return divideA(value, b.substring(2, b.length - 1).toInt())
        } else if (b[2] == '-') {
            return aToB(value, b[1].digitToInt(), b[4].digitToInt())
        }

        return appendA(value, b[1].digitToInt())
    }

    private fun pressButtonRecurse(value: Int, numbers: MutableSet<Int>, level: Int) {
        if (level == 0) {
            return
        }

        buttons.forEach { button ->
            val newValue = pressButton(value, button)
            if (value != newValue) {
                // something changed
                numbers.add(newValue)
                // recurse
                pressButtonRecurse(newValue, numbers, level - 1)
            }
        }
    }

    private fun pressButton4DigitRecurse(value: Int, numbers: MutableSet<Int>) {
        buttons.forEach { button ->
            val newValue = pressButton(value, button)
            if ((newValue < 10000) && (value != newValue)) {
                // something changed
                if (!numbers.contains(newValue)) {
                    numbers.add(newValue)
                    // recurse if possible
                    pressButton4DigitRecurse(newValue, numbers)
                }
            }
        }
    }

    fun part1(): Int {
        val numbers = mutableSetOf<Int>()

        numbers.add(0)
        pressButtonRecurse(0, numbers, 3)

        return numbers.sumOf { it }
    }

    fun part2(): Int {
        val numbers = mutableSetOf<Int>()

        numbers.add(0)
        pressButton4DigitRecurse(0, numbers)

        return numbers.sumOf { it }
    }
}

fun main() {
    val aoc = Day05(File("day05/input.txt").readText())
    println(aoc.part1())
    println(aoc.part2())
}
