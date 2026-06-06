package org.example.project.database.tables

import org.jetbrains.exposed.dao.id.LongIdTable

object CarsTable : LongIdTable("cars") {
    val brand = varchar("brand", 100)
    val model = varchar("model", 100)
    val year = integer("year")
    val price = long("price")
    val description = text("description")
}