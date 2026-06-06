package org.example.project.features.cars.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import org.example.project.features.cars.request.DeleteCarRequest
import org.example.project.features.cars.request.SaveCarRequest
import org.example.project.features.cars.service.CarsService

fun Route.carsRoutes(
    carsService: CarsService
) {

    authenticate("auth-jwt") {

        route("/cars") {

            get {
                call.respond(
                    carsService.getCars()
                )
            }

            post("/save") {
                val principal =
                    call.authentication.principal<JWTPrincipal>()
                val userId =
                    principal!!.payload
                        .getClaim("userId")
                        .asLong()

                val request =
                    call.receive<SaveCarRequest>()

                carsService.saveCar(
                    userId,
                    request.carId
                )

                call.respond(HttpStatusCode.OK)
            }

            get("/saved") {

                val principal =
                    call.principal<JWTPrincipal>()
                        ?: return@get call.respond(HttpStatusCode.Unauthorized)

                val userId =
                    principal.payload
                        .getClaim("userId")
                        .asLong()

                call.respond(
                    carsService.getSavedCars(
                        userId
                    )
                )
            }

            delete("/remove") {

                val principal =
                    call.authentication.principal<JWTPrincipal>()
                        ?: return@delete call.respond(HttpStatusCode.Unauthorized)

                val userId =
                    principal.payload
                        .getClaim("userId")
                        .asLong()

                val request =
                    call.receive<DeleteCarRequest>()

                carsService.removeCar(
                    userId,
                    request.carId
                )

                call.respond(HttpStatusCode.OK)
            }
        }
    }
}