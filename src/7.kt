class ArrayOperations(private val array: IntArray) {

    fun sumOfPositive(): Int {
        return array.filter { it > 0 }.sum()
    }

    fun productOfAll(): Long {
        var product: Long = 1
        for (element in array) {
            product *= element
        }
        return product
    }

    fun average(): Double {
        if (array.isEmpty()) return 0.0
        return array.sum().toDouble() / array.size
    }

    fun printArray() {
        println("Массив: ${array.joinToString()}")
    }
}

fun main() {
    val numbers = intArrayOf(2, -5, 8, -3, 10, -1, 4)

    val arrayOps = ArrayOperations(numbers)

    arrayOps.printArray()

    println("Сумма положительных элементов: ${arrayOps.sumOfPositive()}")
    println("Произведение всех элементов: ${arrayOps.productOfAll()}")
    println("Среднее арифметическое: ${"%.2f".format(arrayOps.average())}")
}