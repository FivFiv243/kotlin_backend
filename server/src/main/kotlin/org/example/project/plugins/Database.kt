package org.example.project.plugins

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database

fun Application.configureDatabase() {

    val config = HikariConfig().apply {

        jdbcUrl = System.getenv("DB_URL") ?: "jdbc:postgresql://localhost:5432/car_catalog"
        driverClassName = "org.postgresql.Driver"

        username = System.getenv("DB_USER") ?: "postgres"
        password = System.getenv("DB_PASSWORD") ?: "postgres"

        maximumPoolSize = 10
        isAutoCommit = false
        transactionIsolation = "TRANSACTION_REPEATABLE_READ"
    }

    val dataSource = HikariDataSource(config)

    Database.connect(dataSource)

    log.info("Database connected successfully")
}