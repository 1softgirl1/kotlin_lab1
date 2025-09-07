class Vector (val x : Double, val y : Double, val z : Double) {
    fun lenght() : Double {
        return Math.sqrt((x*x + y*y + z*z).toDouble())
    }
    infix fun scalar(other: Vector): Double {
        return x * other.x + y * other.y + z * other.z
    }

    operator fun times(other: Vector): Double {
        return x * other.x + y * other.y + z * other.z
    }
}

fun dotProduct(v1: Vector, v2: Vector): Double {
    return v1.x * v2.x + v1.y * v2.y + v1.z * v2.z
}

fun main() {
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(4.0, 5.0, 6.0)
    val v3 = Vector(0.0, 1.0, 0.0)

    println("Длина вектора v1 ${v1.lenght()} ")


    println("Инфиксная запись:")
    println("v1 dot v2 = ${v1 scalar  v2}")
    println("v1 dot v3 = ${v1 scalar v3}")
    println("v3 dot v3 = ${v3 scalar v3}")
    println()


    println("Использование внешней функции:")
    println("dotProduct(v1, v2) = ${dotProduct(v1, v2)}")
    println("dotProduct(v1, v3) = ${dotProduct(v1, v3)}")
    println("dotProduct(v2, v3) = ${dotProduct(v2, v3)}")
    println()

    val result = Vector(1.0, 2.0, 3.0) * Vector(3.0, 2.0, 1.0)
    println("Vector(1.0, 2.0, 3.0) * Vector(3.0, 2.0, 1.0) = $result")
    println()

}