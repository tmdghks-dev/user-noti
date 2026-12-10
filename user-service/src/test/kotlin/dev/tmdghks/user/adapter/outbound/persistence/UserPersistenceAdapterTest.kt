package dev.tmdghks.user.adapter.outbound.persistence

import dev.tmdghks.user.domain.User
import org.junit.jupiter.api.Test
import org.mockito.Mockito.any
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import java.util.Optional
import kotlin.test.assertEquals
import kotlin.test.assertNull

class UserPersistenceAdapterTest {

    private val repository = mock(UserMongoRepository::class.java)
    private val adapter = UserPersistenceAdapter(repository)

    @Test
    fun `User를 UserDocument로 바꿔 저장하고 다시 User로 돌려준다`() {
        `when`(repository.save(any(UserDocument::class.java))).thenAnswer { it.arguments[0] }
        val user = User(id = "u1", name = "홍길동", email = "hong@test.com")

        val saved = adapter.save(user)

        assertEquals(user, saved)
    }

    @Test
    fun `id로 찾으면 User로 변환해 돌려준다`() {
        `when`(repository.findById("u1"))
            .thenReturn(Optional.of(UserDocument("u1", "홍길동", "hong@test.com")))

        assertEquals(User("u1", "홍길동", "hong@test.com"), adapter.findById("u1"))
    }

    @Test
    fun `없는 id면 null을 돌려준다`() {
        `when`(repository.findById("none")).thenReturn(Optional.empty())

        assertNull(adapter.findById("none"))
    }

    @Test
    fun `전체 조회 결과를 User 목록으로 변환한다`() {
        `when`(repository.findAll()).thenReturn(
            listOf(
                UserDocument("u1", "홍길동", "hong@test.com"),
                UserDocument("u2", "김철수", "kimcs@test.com"),
            ),
        )

        assertEquals(listOf("u1", "u2"), adapter.findAll().map { it.id })
    }
}
