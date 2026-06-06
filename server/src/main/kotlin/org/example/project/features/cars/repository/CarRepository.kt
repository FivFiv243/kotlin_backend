package org.example.project.features.cars.repository

import org.example.project.database.tables.CarsTable
import org.example.project.database.tables.UserSavedCarsTable
import org.example.project.features.cars.dto.CarDto
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class CarsRepository {

    fun getAllCars(): List<CarDto> =
        transaction {

            CarsTable
                .selectAll()
                .map {

                    CarDto(
                        id = it[CarsTable.id].value,
                        brand = it[CarsTable.brand],
                        model = it[CarsTable.model],
                        year = it[CarsTable.year],
                        price = it[CarsTable.price],
                        description = it[CarsTable.description]
                    )
                }
        }

    fun saveCar(
        userId: Long,
        carId: Long
    ) {

        transaction {

            UserSavedCarsTable.insert {

                it[UserSavedCarsTable.userId] = userId

                it[UserSavedCarsTable.carId] = carId
            }
        }
    }

    fun getSavedCars(
        userId: Long
    ): List<CarDto> =
        transaction {

            (UserSavedCarsTable innerJoin CarsTable)
                .selectAll()
                .where {
                    UserSavedCarsTable.userId eq userId
                }
                .map {

                    CarDto(
                        id = it[CarsTable.id].value,
                        brand = it[CarsTable.brand],
                        model = it[CarsTable.model],
                        year = it[CarsTable.year],
                        price = it[CarsTable.price],
                        description = it[CarsTable.description]
                    )
                }
        }
    fun removeCar(
        userId: Long,
        carId: Long
    ) {
        transaction {
            UserSavedCarsTable.deleteWhere {
                (UserSavedCarsTable.userId eq userId) and
                        (UserSavedCarsTable.carId eq carId)
            }
        }
    }
}