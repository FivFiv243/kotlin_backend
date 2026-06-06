package org.example.project.features.auth.response

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val token: String
)