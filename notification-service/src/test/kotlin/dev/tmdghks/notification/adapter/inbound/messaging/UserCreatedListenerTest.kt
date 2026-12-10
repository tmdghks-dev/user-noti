package dev.tmdghks.notification.adapter.inbound.messaging

import dev.tmdghks.notification.application.port.inbound.SendWelcomeEmailUseCase
import org.junit.jupiter.api.Test
import java.time.Instant
import kotlin.test.assertEquals

class UserCreatedListenerTest {

    @Test
    fun `user_created_v1 메시지를 받으면 payload로 이메일 발송을 요청한다`() {
        val sent = mutableListOf<Triple<String, String, String>>()
        val useCase = object : SendWelcomeEmailUseCase {
            override fun send(userId: String, name: String, email: String) {
                sent += Triple(userId, name, email)
            }
        }
        val listener = UserCreatedListener(useCase)
        val event = UserCreatedEvent(
            metadata = EventMetadata("e1", "user.created", 1, Instant.now()),
            payload = UserCreatedPayload("u1", "홍길동", "hong@test.com"),
        )

        listener.onUserCreated(event)

        assertEquals(listOf(Triple("u1", "홍길동", "hong@test.com")), sent)
    }
}
