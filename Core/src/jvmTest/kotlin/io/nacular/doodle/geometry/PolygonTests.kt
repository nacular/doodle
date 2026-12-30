package io.nacular.doodle.geometry

import kotlin.test.Test
import kotlin.test.expect

/**
 * Created by Nicholas Eddy on 4/30/24.
 */
class PolygonTests {
    @Test
    fun `contains preserves fractional distances from edges in either winding order`() {
        val triangle = ConvexPolygon(Point.Origin, Point(1, 0), Point(0, 1))

        listOf(triangle, triangle.reversed()).forEach {
            expect(true)  { Point(0.25, 0.25) in it }
            expect(false) { Point(0.75, 0.75) in it }
        }
    }

    @Test
    fun `bounding box is rect`() {
        val rect = Rectangle(10.0, 45.0, 67.8, 1809.3)

        expect(rect) { rect.boundingRectangle }
    }

    @Test
    fun `bounding box works for star`() {
        val radius = 10.0
        val circle = Circle(Point(radius, radius), radius)
        val star   = star(circle, points = 5, innerCircle = circle.inset(radius * 0.5))!!

        val minX = star.points.minBy { it.x }.x
        val minY = star.points.minBy { it.y }.y
        val maxX = star.points.maxBy { it.x }.x
        val maxY = star.points.maxBy { it.y }.y

        expect(Rectangle(minX, minY, (maxX - minX), (maxY - minY))) { star.boundingRectangle }
    }
}