open class Vehicle(){
    open var speed: Double = 0.0
    open var name: String = "Name"

    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat: Vehicle() {
    override var speed: Double = 40.0
    override var name: String = "Лодка"

    override fun start() {
        println("$name отплывает от причала со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name причалила к берегу")
    }
}

class Airplane : Vehicle() {
    override var speed: Double = 800.0
    override var name: String = "Самолет"

    override fun start() {
        println("$name взлетает со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name приземлился в аэропорту")
    }
}

class Tank : Vehicle() {
    override var speed: Double = 60.0
    override var name: String = "Танк"

    override fun start() {
        println("$name начинает движение по пересеченной местности со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился для ведения огня")
    }

}

fun main() {
    val boat = Boat()
    val airplane = Airplane()
    val tank = Tank()

    boat.start()
    boat.stop()
    println()

    airplane.start()
    airplane.stop()
    println()

    tank.start()
    tank.stop()
    println()

}