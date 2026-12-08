package com.example.rmp_pr5_savitsin.data

import java.util.Locale

object ProductRepository {
    val products: List<Product> = listOf(
        Product(
            id = 1,
            name = "Смартфон X100",
            description = "Мощный смартфон с AMOLED-экраном 120 Гц и батареей 5000 мАч.",
            article = "ART-001",
            category = "Смартфоны",
            price = 45990.00,
            country = "США"
        ),
        Product(
            id = 2,
            name = "Наушники TWS Pro",
            description = "Беспроводные наушники с активным шумоподавлением и кейсом.",
            article = "ART-002",
            category = "Аксессуары",
            price = 8990.50,
            country = "Китай"
        ),
        Product(
            id = 3,
            name = "Ноутбук Ultra 14",
            description = "Тонкий и легкий ноутбук для работы и учебы. 16 ГБ ОЗУ, 512 ГБ SSD.",
            article = "ART-003",
            category = "Ноутбуки",
            price = 74900.00,
            country = "Китай"
        )
    )

    fun getById(id: Int): Product? = products.firstOrNull { it.id == id }

    fun formatPrice(price: Double): String {
        return String.format(Locale.getDefault(), "%.2f руб.", price)
    }
}