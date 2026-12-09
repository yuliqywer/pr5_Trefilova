package com.example.pr5_2

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val weight: String,
    val expirationDate: String,
    val calories: Int,
    val country: String,
    val discount: Int
)

object ProductRepository {
    val products = listOf(
        Product(
            id = 1,
            title = "Молоко 3.2%",
            description = "Пастеризованное молоко в мягкой упаковке.",
            category = "Молочные продукты",
            price = 89.90,
            weight = "1 л",
            expirationDate = "7 суток",
            calories = 60,
            country = "Россия",
            discount = 0
        ),
        Product(
            id = 2,
            title = "Сыр Гауда",
            description = "Полутвердый сыр, нарезка.",
            category = "Молочные продукты",
            price = 250.00,
            weight = "200 г",
            expirationDate = "30 суток",
            calories = 356,
            country = "Беларусь",
            discount = 15
        ),
        Product(
            id = 3,
            title = "Куриное филе",
            description = "Охлажденное филе грудки.",
            category = "Мясо и птица",
            price = 320.50,
            weight = "1 кг",
            expirationDate = "5 суток",
            calories = 165,
            country = "Россия",
            discount = 0
        )
    )
}