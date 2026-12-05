fun main() {
    fun solve(barcode: String): Int {
        val pattern = CharArray(barcode.length)
        size@ for (size in 1 until barcode.length) {
            pattern.fill('?', 0, size + 1)
            color@ for ((i, color) in barcode.withIndex()) {
                if (color == '?') {
                    continue@color
                }

                val index = i % size
                if (pattern[index] != '?' && pattern[index] != color) {
                    continue@size
                }
                pattern[index] = color
            }
            return size
        }
        return barcode.length
    }

    fun part1(input: List<String>) = input.sumOf(::solve)

    fun part2(input: List<String>) = solve(input.joinToString(""))

    val testInput1 = readInput("Day04_test_1")
    check(part1(testInput1) == 16)
    val testInput2 = readInput("Day04_test_2")
    check(part2(testInput2) == 16)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
