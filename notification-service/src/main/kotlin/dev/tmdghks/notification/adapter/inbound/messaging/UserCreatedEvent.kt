package dev.tmdghks.notification.adapter.inbound.messaging

import java.time.Instant

data class EventMetadata(
    val eventId: String,
    val eventType: String,
    val version: Int,
    val occurredAt: Instant,
)

data class UserCreatedPayload(
    val userId: String,
    val name: String,
    val email: String,
)

data class UserCreatedEvent(
    val metadata: EventMetadata,
    val payload: UserCreatedPayload,
)
