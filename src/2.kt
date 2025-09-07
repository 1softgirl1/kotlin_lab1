
fun main() {
    var arr = arrayOf<Int>()

    do {
        var num = readln().toInt()
        arr = arr.plus(num)

    } while (num != 0)

    println(arr.contentToString())
    println("Количество введнных чисел: ${arr.size}")
    println("Среднее арифметическое: ${arr.average()}")

}