package org.example.project.features.auth.repository

import org.example.project.database.tables.UsersTable
import org.example.project.models.User
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction


class UserRepository {

    fun findByLogin(login: String): User? =
        transaction {
            UsersTable
                .selectAll()
                .where { UsersTable.login eq login }
                .singleOrNull()
                ?.let {
                    User(
                        id = it[UsersTable.id].value,
                        login = it[UsersTable.login],
                        password = it[UsersTable.password],
                        fullName = it[UsersTable.fullName]
                    )
                }
        }

    fun createUser(
        login: String,
        password: String,
        fullName: String
    ): Long = transaction {

        UsersTable.insertAndGetId {
            it[UsersTable.login] = login
            it[UsersTable.password] = password
            it[UsersTable.fullName] = fullName
        }.value
    }   
}