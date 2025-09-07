fun main() {
    val num = readln()
    val first = num.first()
    val last = num.last()
    val res = first.digitToInt() + last.digitToInt()

    println(res)
}