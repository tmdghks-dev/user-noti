package dev.tmdghks.user.adapter.outbound.messaging

import dev.tmdghks.user.application.port.outbound.UserEventPublisherPort
import dev.tmdghks.user.domain.User
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component
import java.time.Instant
import java.util.UUID

@Component
class RabbitUserEventPublisher(
    private val rabbitTemplate: RabbitTemplate,
) : UserEventPublisherPort {
    override fun publishUserCreated(user: User) {
        val metadata = EventMetadata(
            eventId = UUID.randomUUID().toString(),
            eventType = "user.created",
            version = 1,
            occurredAt = Instant.now(),
        )

        val payload = UserCreatedPayload(userId = user.id, name = user.name, email = user.email)
        val event = UserCreatedEvent(metadata, payload)
        rabbitTemplate.convertAndSend("user.exchange", "user.created.v1", event)
    }
}
