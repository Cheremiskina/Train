package src

import kotlin.random.Random

class Train(private val totalPassengers: Int){
    val wagons = mutableListOf<Wagon>()

    init {
        var remainingPassengers = totalPassengers
        while (remainingPassengers > 0) {
            val wagonCapacity = Random.nextInt(5, 26)
            wagons.add(Wagon(wagonCapacity))
            remainingPassengers -= wagonCapacity
        }
    }

    fun printTrainInfo() {
        wagons.forEachIndexed { index, wagon ->
            println("Вагон номер ${index + 1} вместимостью ${wagon.capacity} пассажиров")
        }
    }
}