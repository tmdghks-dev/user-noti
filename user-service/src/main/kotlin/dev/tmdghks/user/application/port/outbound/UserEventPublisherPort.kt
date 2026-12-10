package dev.tmdghks.user.application.port.outbound

import dev.tmdghks.user.domain.User

interface UserEventPublisherPort {
    fun publishUserCreated(user: User)
}
