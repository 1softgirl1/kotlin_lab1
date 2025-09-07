fun main() {

    val a = (0..10).random()

    do {
        val b = readln().toInt()
        if (b > a) {
            println("Много")
        }
        else {
           println("Мало")
        }
    } while (a != b)
    print("Угадал")

}