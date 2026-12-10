package dev.tmdghks.notification.adapter.inbound.messaging

import dev.tmdghks.notification.application.port.inbound.SendWelcomeEmailUseCase
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component

@Component
class UserCreatedListener(
    private val sendWelcomeEmailUseCase: SendWelcomeEmailUseCase,
) {
    @RabbitListener(queues = [RabbitConfig.QUEUE])
    fun onUserCreated(event: UserCreatedEvent) {
        val payload = event.payload
        sendWelcomeEmailUseCase.send(payload.userId, payload.name, payload.email)
    }
}
