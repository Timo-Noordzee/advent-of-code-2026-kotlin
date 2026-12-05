package util

data class Vector2(val x: Int, val y: Int) {

    operator fun plus(v: Vector2) = Vector2(x + v.x, y + v.y)

    operator fun minus(v: Vector2) = Vector2(x - v.x, y - v.y)

    fun rotate90Clockwise() = Vector2(-y, x)

    fun rotate90CounterClockwise() = Vector2(y, -x)

    fun rotate180() = Vector2(-x, -y)
}