package org.example.project.plugins

import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

import org.example.project.features.auth.repository.UserRepository
import org.example.project.features.auth.routes.authRoutes
import org.example.project.features.auth.service.AuthService
import org.example.project.features.cars.repository.CarsRepository
import org.example.project.features.cars.routes.carsRoutes
import org.example.project.features.cars.service.CarsService
import org.example.project.security.JwtService

fun Application.configureRouting() {

    val userRepository = UserRepository()
    val carsRepository = CarsRepository()

    val jwtService = JwtService()

    val authService = AuthService(userRepository, jwtService)

    val carsService = CarsService(carsRepository)

    routing {
        get("/ping") {
            call.respondText("pong")
        }
        get("/_info") {
            call.respond(
                mapOf(
                    "status" to "ok",
                    "service" to "car-catalog-api"
                )
            )
        }
        authRoutes(authService)
        carsRoutes(carsService)
    }
}