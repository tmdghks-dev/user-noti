package dev.tmdghks.user.adapter.inbound.graphql

import dev.tmdghks.user.application.port.inbound.CreateUserUseCase
import dev.tmdghks.user.application.port.inbound.GetUserUseCase
import dev.tmdghks.user.domain.User
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class UserGraphqlControllerTest {

    private val hong = User(id = "u1", name = "홍길동", email = "hong@test.com")

    private val createUserUseCase = object : CreateUserUseCase {
        override fun create(name: String, email: String) = User(id = "new", name = name, email = email)
    }

    private val getUserUseCase = object : GetUserUseCase {
        override fun getById(id: String) = if (id == hong.id) hong else null
        override fun getAll() = listOf(hong)
    }

    private val controller = UserGraphqlController(createUserUseCase, getUserUseCase)

    @Test
    fun `createUser는 유스케이스에 위임한다`() {
        assertEquals(User("new", "김철수", "kimcs@test.com"), controller.createUser("김철수", "kimcs@test.com"))
    }

    @Test
    fun `user는 id로 조회하고 없으면 null`() {
        assertEquals(hong, controller.user("u1"))
        assertNull(controller.user("none"))
    }

    @Test
    fun `users는 전체 목록을 돌려준다`() {
        assertEquals(listOf(hong), controller.users())
    }
}
