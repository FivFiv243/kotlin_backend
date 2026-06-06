package org.example.project.database.tables

import org.jetbrains.exposed.dao.id.LongIdTable

object UserSavedCarsTable : LongIdTable("user_saved_cars") {

    val userId = long("user_id")

    val carId = reference(
        "car_id",
        CarsTable
    )
}