fun main() {
    fun solve(input: List<String>, sortedBy: (Map.Entry<String, Int>) -> Int) = input
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy(sortedBy)
        .take(3)
        .map { it.key.toInt() }
        .product()

    fun part1(input: List<String>) = solve(input) { -it.value }

    fun part2(input: List<String>) = solve(input) { it.value }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
