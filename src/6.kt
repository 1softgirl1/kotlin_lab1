fun main(){
    quadraticRoot(-1,7,8)
    quadraticRoot(4,4,1)
    quadraticRoot(2,1,1)

}

fun sqr(n: Int) : Int{
    return n * n
}

fun discriminant(a: Int, b: Int, c: Int) : Int {
    return sqr(b) - 4 * a * c
}

fun rootsNumber(a: Int, b: Int, c: Int): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0 -> 2
        d == 0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Int, b: Int, c: Int) {
    val d = discriminant(a, b, c)

    when (rootsNumber(a, b, c)) {
        2 -> {
            val sqrtD = Math.sqrt(d.toDouble())
            val x1 = (-b + sqrtD) / (2 * a)
            val x2 = (-b - sqrtD) / (2 * a)
            println("Корни квадратного уравнения: x1=$x1, x2=$x2")
        }
        1 -> {
            val x = -b / (2.0 * a)
            println("Корень квадратного уравнения: x=$x")
        }
        0 -> {
            println("Квадратное уравнение не имеет действительных корней")
        }
    }
}