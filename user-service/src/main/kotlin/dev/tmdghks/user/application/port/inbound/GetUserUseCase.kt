package dev.tmdghks.user.application.port.inbound

import dev.tmdghks.user.domain.User

interface GetUserUseCase {
    fun getById(id: String): User?
    fun getAll(): List<User>
}
