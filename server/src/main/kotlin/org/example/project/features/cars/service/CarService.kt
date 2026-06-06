package org.example.project.features.cars.service

import org.example.project.features.cars.repository.CarsRepository

class CarsService(
    private val repository: CarsRepository
) {

    fun getCars() =
        repository.getAllCars()

    fun saveCar(userId: Long, carId: Long) =
        repository.saveCar(userId, carId)

    fun getSavedCars(userId: Long) =
        repository.getSavedCars(userId)

    fun removeCar(
        userId: Long,
        carId: Long
    ) =
        repository.removeCar(
            userId,
            carId
        )
}