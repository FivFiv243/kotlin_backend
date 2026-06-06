package org.example.project

import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import org.example.project.config.configureSecurity
import org.example.project.plugins.configureDatabase
import org.example.project.plugins.configureMonitoring
import org.example.project.plugins.configureRouting
import org.example.project.plugins.configureSerialization

fun main(args: Array<String>) {
    embeddedServer(
        Netty,
        port = System.getenv("PORT")?.toInt() ?: 8080,
        host = "0.0.0.0",
        module = Application::module
    ).start(wait = true)
//    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureMonitoring()
    configureDatabase()
    configureSecurity()
    configureRouting()
}