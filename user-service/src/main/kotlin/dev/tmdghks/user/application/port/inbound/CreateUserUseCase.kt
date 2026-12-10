package dev.tmdghks.user.application.port.inbound

import dev.tmdghks.user.domain.User

interface CreateUserUseCase {
    fun create(name: String, email: String): User
}
