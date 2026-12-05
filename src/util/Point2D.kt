package util

data class Point2D(val x: Int, val y: Int) {

    operator fun minus(other: Point2D) = Vector2(x - other.x, y - other.y)

    operator fun plus(v: Vector2) = Point2D(x + v.x, y + v.y)
}