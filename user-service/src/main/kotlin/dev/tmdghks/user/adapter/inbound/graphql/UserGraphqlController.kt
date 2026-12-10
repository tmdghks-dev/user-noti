package dev.tmdghks.user.adapter.inbound.graphql

import dev.tmdghks.user.application.port.inbound.CreateUserUseCase
import dev.tmdghks.user.application.port.inbound.GetUserUseCase
import dev.tmdghks.user.domain.User
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.MutationMapping
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.stereotype.Controller

@Controller
class UserGraphqlController(
    private val createUserUseCase: CreateUserUseCase,
    private val getUserUseCase: GetUserUseCase,
) {
    @MutationMapping
    fun createUser(@Argument name: String, @Argument email: String): User =
        createUserUseCase.create(name, email)

    @QueryMapping
    fun user(@Argument id: String): User? =
        getUserUseCase.getById(id)

    @QueryMapping
    fun users(): List<User> =
        getUserUseCase.getAll()
}
