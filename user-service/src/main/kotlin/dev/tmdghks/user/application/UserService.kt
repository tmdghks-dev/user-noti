package dev.tmdghks.user.application

import dev.tmdghks.user.application.port.inbound.CreateUserUseCase
import dev.tmdghks.user.application.port.inbound.GetUserUseCase
import dev.tmdghks.user.application.port.outbound.UserEventPublisherPort
import dev.tmdghks.user.application.port.outbound.UserRepositoryPort
import dev.tmdghks.user.domain.User
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepositoryPort,
    private val eventPublisher: UserEventPublisherPort,
) : CreateUserUseCase, GetUserUseCase {

    override fun create(name: String, email: String): User {
        val saved = userRepository.save(User(name = name, email = email))
        // 저장이 성공해야 여기까지 온다. 저장에서 예외가 나면 발행하지 않는다.
        eventPublisher.publishUserCreated(saved)
        return saved
    }

    override fun getById(id: String): User? = userRepository.findById(id)

    override fun getAll(): List<User> = userRepository.findAll()
}
