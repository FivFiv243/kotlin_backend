package org.example.project.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.*

class JwtService {

    private val secret = "super-secret"

    private val issuer = "car-catalog"

    private val algorithm =
        Algorithm.HMAC256(secret)

    fun generateToken(
        userId: Long,
        login: String
    ): String {

        return JWT.create()
            .withIssuer(issuer)
            .withClaim("userId", userId)
            .withClaim("login", login)
            .withExpiresAt(
                Date(
                    System.currentTimeMillis() +
                            86400000
                )
            )
            .sign(algorithm)
    }
}