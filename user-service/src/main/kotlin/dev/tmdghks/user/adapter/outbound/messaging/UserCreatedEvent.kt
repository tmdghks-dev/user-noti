package dev.tmdghks.user.adapter.outbound.messaging

import java.time.Instant

// 이벤트 = metadata(버전 관리용 정보) + payload(실제 데이터)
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
