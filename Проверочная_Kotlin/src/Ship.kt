class Ship (
    val name: String,
    val length: Double,
    val speed: Double,
    val capacity: Int)
{
    fun calculateTravelTime(distance: Double): Double {
        return if (speed > 0) distance / speed else 0.0
    }
    fun calculateEfficiency(): Double {
        return if (length > 0) capacity / length else 0.0
    }
    fun printInfo() {
        println("Информация о корабле:")
        println("Название: $name")
        println("Длинна: ${"%.1f".format(length)} м")
        println("Скорость: ${"%.1f".format(speed)} узлов")
        println("Длинна: $capacity пассажиров")
        println("Эффективность: ${"%.2f".format(calculateEfficiency())} пасс/м^2")
    }
}
fun main() {
    println("МОРСКОЙ РЕЕСТР КОРАБЛЕЙ")
    val ships = arrayOfNulls<Ship>(3)
    for (i in 0 until 3) {
        println("\nВвод данных для корабля ${i + 1}")
        print("Введите название корабля: ")
        val name = readLine() ?: ""
        print("Введите длину корабля (метры): ")
        val length = readLine()?.toDoubleOrNull() ?: 0.0
        print("Введите скорость корабля (узлы): ")
        val speed = readLine()?.toDoubleOrNull() ?: 0.0
        print("Введите вместимость (пассажиры): ")
        val capacity = readLine()?.toIntOrNull() ?: 0
        ships[i] = Ship(name, length, speed, capacity)
    }
    println("Список кораблей")
    for (i in 0 until 3) {
        println("\nКорабль ${i + 1}:")
        ships[i]?.printInfo()
    }
    println("\nРасчет времени в пути")
    print("Введите расстояние для расчёта (морские мили): ")
    val distance = readLine()?.toDoubleOrNull() ?: 500.0
    for (ship in ships) {
        if (ship != null) {
            val time = ship.calculateTravelTime(distance)
            println("${ship.name}: $distance миль = ${"%.1f".format(time)} часов")
        }
    }
    println("\nПроверка 1: САМЫЙ БЫСТРЫЙ")
    var fastestShip = ships[0]
    for (ship in ships) {
        if (ship != null && fastestShip != null) {
            if (ship.speed > fastestShip.speed) {
                fastestShip = ship
            }
        }
    }
    if (fastestShip != null) {
        println("Самый быстрый: ${fastestShip.name} (${fastestShip.speed} узлов)")
    }
    println("\nПроверка 2: САМЫЙ ВМЕСТИТЕЛЬНЫЙ")
    var largestShip = ships[0]
    for (ship in ships) {
        if (ship != null && largestShip != null) {
            if (ship.capacity > largestShip.capacity) {
                largestShip = ship
            }
        }
    }
    if (largestShip != null) {
        println("Самый вместительный: ${largestShip.name} (${largestShip.capacity} пассажиров)")
    }
    println("\nПроверка 3: КОРАБЛИ СО СКОРОСТЬЮ > 20 УЗЛОВ ")
    var hasFastShips = false
    for (ship in ships) {
        if (ship != null && ship.speed > 20) {
            println("${ship.name} - ${ship.speed} узлов")
            hasFastShips = true
        }
    }
    if (!hasFastShips) {
        println("Нет кораблей со скоростью > 20 узлов")
    }
    println("\nПроверка 4: СРЕДНЯЯ ЭФФЕКТИВНОСТЬ")
    var totalEfficiency = 0.0
    var count = 0
    for (ship in ships) {
        if (ship != null) {
            totalEfficiency += ship.calculateEfficiency()
            count++
        }
    }
    if (count > 0) {
        val averageEfficiency = totalEfficiency / count
        println("Средняя эффективность: ${"%.2f".format(averageEfficiency)} пасс/м")
    }
}