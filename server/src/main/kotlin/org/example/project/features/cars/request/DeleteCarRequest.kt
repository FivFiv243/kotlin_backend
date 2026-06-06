package org.example.project.features.cars.request

import kotlinx.serialization.Serializable

@Serializable
data class DeleteCarRequest(
    val carId: Long
)