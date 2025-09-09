package src

import kotlin.random.Random

class Direction {
    val startCity: String
    val endCity: String
    private val cities = listOf(
        "Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань",
        "Нижний Новгород", "Челябинск", "Омск", "Самара", "Ростов-на-Дону",
        "Уфа", "Красноярск", "Воронеж", "Пермь", "Волгоград", "Барнаул", "Бийск",
        "Киров"
    )

    init {
        val shuffledCities = cities.shuffled(Random)
        startCity = shuffledCities[0]
        endCity = shuffledCities.first {it != startCity}
    }
}