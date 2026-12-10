package dev.tmdghks.user.adapter.outbound.messaging

import dev.tmdghks.user.domain.User
import org.junit.jupiter.api.Test
import org.mockito.ArgumentCaptor
import org.mockito.Mockito.eq
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.springframework.amqp.rabbit.core.RabbitTemplate
import kotlin.test.assertEquals

class RabbitUserEventPublisherTest {

    private val rabbitTemplate = mock(RabbitTemplate::class.java)
    private val publisher = RabbitUserEventPublisher(rabbitTemplate)

    @Test
    fun `user_created_v1 라우팅 키로 metadata와 payload를 담은 이벤트를 보낸다`() {
        val user = User(id = "u1", name = "홍길동", email = "hong@test.com")

        publisher.publishUserCreated(user)

        val captor = ArgumentCaptor.forClass(Any::class.java)
        verify(rabbitTemplate).convertAndSend(eq("user.exchange"), eq("user.created.v1"), captor.capture())
        val event = captor.value as UserCreatedEvent

        assertEquals(UserCreatedPayload(userId = "u1", name = "홍길동", email = "hong@test.com"), event.payload)
        assertEquals("user.created", event.metadata.eventType)
        assertEquals(1, event.metadata.version)
    }
}
