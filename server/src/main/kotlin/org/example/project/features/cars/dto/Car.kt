package org.example.project.features.cars.dto

import kotlinx.serialization.Serializable

@Serializable
data class CarDto(
    val id: Long,
    val brand: String,
    val model: String,
    val year: Int,
    val price: Long,
    val description: String
)