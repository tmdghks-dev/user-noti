package dev.tmdghks.user.application.port.outbound

import dev.tmdghks.user.domain.User

interface UserRepositoryPort {
    fun save(user: User): User
    fun findById(id: String): User?
    fun findAll(): List<User>
}
