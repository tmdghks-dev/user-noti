package dev.tmdghks.user.application

import dev.tmdghks.user.application.port.outbound.UserEventPublisherPort
import dev.tmdghks.user.application.port.outbound.UserRepositoryPort
import dev.tmdghks.user.domain.User
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class UserServiceTest {

    // 호출 순서를 기록하는 가짜 저장소/발행기
    private val calls = mutableListOf<String>()

    private val repository = object : UserRepositoryPort {
        val store = mutableMapOf<String, User>()
        var failOnSave = false

        override fun save(user: User): User {
            if (failOnSave) throw RuntimeException("DB 저장 실패")
            calls += "save"
            store[user.id] = user
            return user
        }

        override fun findById(id: String): User? = store[id]
        override fun findAll(): List<User> = store.values.toList()
    }

    private val publisher = object : UserEventPublisherPort {
        val published = mutableListOf<User>()

        override fun publishUserCreated(user: User) {
            calls += "publish"
            published += user
        }
    }

    private val service = UserService(repository, publisher)

    @Test
    fun `회원을 생성하면 저장한 뒤 이벤트를 발행한다`() {
        val user = service.create("홍길동", "hong@test.com")

        assertEquals("홍길동", user.name)
        assertEquals("hong@test.com", user.email)
        assertEquals(user, repository.store[user.id])
        assertEquals(listOf(user), publisher.published)
        assertEquals(listOf("save", "publish"), calls)
    }

    @Test
    fun `DB 저장이 실패하면 이벤트를 발행하지 않는다`() {
        repository.failOnSave = true

        assertThrows<RuntimeException> { service.create("홍길동", "hong@test.com") }

        assertTrue(publisher.published.isEmpty())
    }

    @Test
    fun `id로 회원을 조회한다`() {
        val user = service.create("홍길동", "hong@test.com")

        assertEquals(user, service.getById(user.id))
    }

    @Test
    fun `없는 id로 조회하면 null을 반환한다`() {
        assertNull(service.getById("없는아이디"))
    }

    @Test
    fun `전체 회원을 조회한다`() {
        service.create("홍길동", "hong@test.com")
        service.create("김철수", "kimcs@test.com")

        assertEquals(setOf("홍길동", "김철수"), service.getAll().map { it.name }.toSet())
    }
}
