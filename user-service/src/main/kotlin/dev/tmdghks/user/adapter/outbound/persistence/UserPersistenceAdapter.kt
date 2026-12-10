package dev.tmdghks.user.adapter.outbound.persistence

import dev.tmdghks.user.application.port.outbound.UserRepositoryPort
import dev.tmdghks.user.domain.User
import org.springframework.stereotype.Component

@Component
class UserPersistenceAdapter(
    private val repository: UserMongoRepository,
) : UserRepositoryPort {
    override fun save(user: User): User =
        repository.save(UserDocument.from(user)).toDomain()

    override fun findById(id: String): User? =
        repository.findById(id).orElse(null)?.toDomain()

    override fun findAll(): List<User> =
        repository.findAll().map { it.toDomain() }
}
