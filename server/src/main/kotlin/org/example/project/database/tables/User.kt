package org.example.project.database.tables

import org.jetbrains.exposed.dao.id.LongIdTable


object UsersTable : LongIdTable("users") {

    val login = varchar("login", 50).uniqueIndex()

    val password =
        varchar("password", 255)

    val fullName =
        varchar("fullname", 100)
}