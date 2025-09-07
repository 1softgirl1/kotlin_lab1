fun main() {
    val arr = arrayOf(1,4,3,1,5,6,7,8,11,10)
    use_for(arr)
    use_while(arr)
    use_forEach(arr)
}

fun use_for(arr: Array<Int>) {
    var mult = arr[0]
    var min = arr[0]
    var max = arr[0]
    for(index in 1..<arr.size) {
        if (arr[index] > arr[index - 1] && arr[index] > arr[index + 1] ) {
            print("${arr[index]} ")
        }
        if (arr[index] > max) {
            max = arr[index]
        }
        if (arr[index] < min) {
            min = arr[index]
        }
        mult *= arr[index]
    }
    println()
    println("Произведение элементов $mult ")
    println("Максимальный элемент $max")
    println("Минимальный элемент $min")
}

fun use_while(arr: Array<Int>) {
    var index = 1
    var mult = arr[0]
    var min = arr[0]
    var max = arr[0]
    while(index < arr.size) {
        if (arr[index] > arr[index - 1] && arr[index] > arr[index + 1] ) {
            print("${arr[index]} ")
        }
        if (arr[index] > max) {
            max = arr[index]
        }
        if (arr[index] < min) {
            min = arr[index]
        }
        mult *= arr[index]
        index++
    }
    println()
    println("Произведение элементов $mult ")
    println("Максимальный элемент $max")
    println("Минимальный элемент $min")
}
fun use_forEach(arr: Array<Int>) {
    var mult = arr[0]
    var min = arr[0]
    var max = arr[0]
    arr.forEachIndexed { index, value ->
        if (index > 0 && index < arr.size) {
            if (value > arr[index - 1] && value > arr[index + 1]) {
                print("$value ")
            }
            if (value > max) {
                max = value
            }
            if (value < min) {
                min = value
            }
            mult *= value
        }
    }
    println()
    println("Произведение элементов $mult ")
    println("Максимальный элемент $max")
    println("Минимальный элемент $min")
}

