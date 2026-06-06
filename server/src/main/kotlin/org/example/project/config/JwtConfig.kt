package org.example.project.config

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity() {

    val secret = "super-secret"
    val issuer = "car-catalog"
    val algorithm = Algorithm.HMAC256(secret)

    install(Authentication) {

        jwt("auth-jwt") {

            verifier(
                JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build()
            )

            validate { credential ->
                println("VALIDATE CALLED")
                JWTPrincipal(credential.payload)
            }
        }
    }
}