package org.example.project.features.auth.routes

import org.example.project.features.auth.service.AuthService
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.project.features.auth.response.AuthResponse
import org.example.project.features.auth.request.LoginRequest
import org.example.project.features.auth.request.RegisterRequest

fun Route.authRoutes(
    authService: AuthService
) {

    route("/auth") {

        post("/register") {
            val request =
                call.receive<RegisterRequest>()

            val token = authService.register(request)

            call.respond(
                HttpStatusCode.Created,
                AuthResponse(token)
            )
        }

        post("/login") {

            val request =
                call.receive<LoginRequest>()

            val token =
                authService.login(request)

            call.respond(
                HttpStatusCode.OK,
                AuthResponse(token)
            )
        }
    }
}