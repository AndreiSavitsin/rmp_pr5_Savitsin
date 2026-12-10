package com.example.rmp_pr5_savitsin.data

import java.util.Locale

object SpecialityRepository {
    val specialities: List<Speciality> = listOf(
        Speciality(
            id = 1,
            name = "Программист",
            description = "Разработка ПО и мобильных приложение",
            code = "09.02.07",
            term = 4.0,
            qualification = "Разработчик веб и мультмедийных приложений"
        ),
        Speciality(
            id= 2,
            name = "Сетевой администратор",
            description = "Обеспечение работы сетей",
            code = "09.02.06",
            term = 4.0,
            qualification = "Сетевое и систменое администрирование"
        )
    )

    fun getById(id: Int): Speciality? = specialities.firstOrNull { it.id == id }


}