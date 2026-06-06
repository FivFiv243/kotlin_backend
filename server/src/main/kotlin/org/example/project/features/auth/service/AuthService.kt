package org.example.project.features.auth.service

import org.example.project.features.auth.repository.UserRepository
import org.example.project.features.auth.request.LoginRequest
import org.example.project.features.auth.request.RegisterRequest
import org.example.project.security.JwtService
import org.example.project.security.PasswordHasher


class AuthService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService
) {

    fun register(request: RegisterRequest): String {

        val existingUser =
            userRepository.findByLogin(request.login)

        require(existingUser == null) {
            "Пользователь уже существует"
        }

        val hashedPassword =
            PasswordHasher.hash(request.password)

        val userId =
            userRepository.createUser(
                login = request.login,
                password = hashedPassword,
                fullName = request.fullName
            )

        return jwtService.generateToken(
            userId = userId,
            login = request.login
        )
    }

    fun login(request: LoginRequest): String {

        val user =
            userRepository.findByLogin(request.login)
                ?: throw IllegalArgumentException(
                    "Неверный логин или пароль"
                )

        val validPassword =
            PasswordHasher.verify(
                request.password,
                user.password
            )

        require(validPassword) {
            "Неверный логин или пароль"
        }

        return jwtService.generateToken(
            userId = user.id,
            login = user.login
        )
    }
}