package org.example.project.models

data class User(
    val id: Long,
    val login: String,
    val password: String,
    val fullName: String
)