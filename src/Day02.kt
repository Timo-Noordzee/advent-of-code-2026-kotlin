fun main() {
    fun calculateDistances(): Array<IntArray> {
        val waypoint = "roygbv"
        val distance = Array(26) { IntArray(26) }
        for (i in waypoint.indices) {
            val from = waypoint[i] - 'a'
            for (j in waypoint.indices) {
                val to = waypoint[j] - 'a'
                distance[from][to] = when (val value = (j - i).mod(waypoint.length)) {
                    0 -> waypoint.length
                    else -> value
                }
            }
        }
        return distance
    }

    fun part1(input: List<String>): Int {
        val distance = calculateDistances()
        var current = 'r' - 'a'
        var totalDistance = 0
        input.first().forEach { color ->
            totalDistance += distance[current][color - 'a']
            current = color - 'a'
        }
        return totalDistance
    }

    fun part2(input: List<String>): Int {
        val distance = calculateDistances()
        val colorCount = input.first().groupingBy { it }.eachCount()

        var current = 'r' - 'a'
        var totalDistance = colorCount.getOrDefault('r', 0) * 6
        for (color in "vbgyo") {
            val count = colorCount[color] ?: continue
            totalDistance += distance[current][color - 'a'] // Move from current color to next color
            totalDistance += (count - 1).coerceAtLeast(0) * 6
            current = color - 'a'
        }
        return totalDistance
    }

    check(part1(listOf("obbvb")) == 16)
    check(part2(listOf("vrvbvg")) == 33)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
