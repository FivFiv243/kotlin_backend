package org.example.project.features.cars.request

import kotlinx.serialization.Serializable

@Serializable
data class SaveCarRequest(
    val carId: Long
)