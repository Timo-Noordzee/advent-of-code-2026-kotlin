private typealias MicrowaveButton = (Int) -> Int

fun main() {
    fun parseButtons(input: List<String>): List<(Int) -> Int> {
        fun multiply(num: Int): MicrowaveButton = { value -> value * num }
        fun divide(num: Int): MicrowaveButton = { value -> value / num }
        fun toOctal(): MicrowaveButton = { value -> value.toString(8).toInt() }
        fun removeLast(): MicrowaveButton = { value -> value / 10 }
        fun append(num: Int): MicrowaveButton = { value -> value * 10 + num }
        fun replace(from: Char, to: Char): MicrowaveButton = { value -> value.toString().replace(from, to).toInt() }

        return input.first().split(' ').map {
            val button = it.removeSurrounding("[", "]")
            when (button[0]) {
                '*' -> multiply(button[1].digitToInt())
                '/' -> divide(button[1].digitToInt())
                'o' -> toOctal()
                'b' -> removeLast()
                else if (button.length == 1) -> append(button[0].digitToInt())
                else -> replace(button[0], button[3])
            }
        }
    }

    fun solve(input: List<String>, maxDepth: Int): Int {
        val buttons = parseButtons(input)
        val numbers = mutableSetOf<Int>()
        val queue = ArrayDeque<Int>()
        queue.add(0)

        while (queue.isNotEmpty()) {
            val state = queue.removeFirst()
            val number = state and 0xFFFF
            val depth = state shr 16

            buttons.forEach { button ->
                val next = button.invoke(number)
                if (next <= 9999 && numbers.add(next)) {
                    if (depth + 1 < maxDepth) {
                        val newState = ((depth + 1) shl 16) + next
                        queue.add(newState)
                    }
                }
            }
        }

        return numbers.sum()
    }

    fun part1(input: List<String>) = solve(input, 3)

    fun part2(input: List<String>) = solve(input, Int.MAX_VALUE)

    val testInput = readInput("Day05_test")
    check(part1(testInput) == 4268)
    check(part2(testInput) == 35332647)

    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
