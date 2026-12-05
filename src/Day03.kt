import util.Point2D

fun main() {
    fun part1(input: List<String>): Int {
        val m = input.size
        var squares = 0
        for (i in input.indices) {
            val line = input[i]
            val trees = line.indices.filter { line[it] == '#' }
            for (j in trees.indices) {
                for (k in j + 1 until trees.size) {
                    val left = trees[j]
                    val right = trees[k]
                    val distance = right - left
                    if (i + distance >= m) {
                        break
                    }

                    val line = input[i + distance]
                    if (line[left] == '#' && line[right] == '#') {
                        squares++
                    }
                }
            }
        }

        return squares
    }

    fun part2(input: List<String>): Int {
        val m = input.size
        val n = input[0].length
        val trees = input.withIndex().flatMap { (i, line) ->
            line.withIndex().mapNotNull { (j, tile) ->
                when (tile) {
                    '#' -> Point2D(j, i)
                    else -> null
                }
            }
        }

        fun isTree(point: Point2D) = point.x in 0 until n && point.y in 0 until m && input[point.y][point.x] == '#'

        var squares = 0
        for (i in trees.indices) {
            for (j in i + 1 until trees.size) {
                val a = trees[i]
                val b = trees[j]
                val vector = b - a
                val rotated = vector.rotate90Clockwise()
                val c = a + rotated
                val d = b + rotated
                if (isTree(c) && isTree(d)) {
                    squares++
                }
            }
        }

        // Each square is counted twice
        return squares / 2
    }

    val testInput1 = readInput("Day03_test_1")
    check(part1(testInput1) == 2)
    val testInput2 = readInput("Day03_test_2")
    check(part2(testInput2) == 196)

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
