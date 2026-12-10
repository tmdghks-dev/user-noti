package dev.tmdghks.notification.application

import dev.tmdghks.notification.application.port.inbound.SendWelcomeEmailUseCase
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class NotificationService : SendWelcomeEmailUseCase {
    private val log = LoggerFactory.getLogger(javaClass)

    override fun send(userId: String, name: String, email: String) {
        log.info("이메일 발송 완료 - userId={}, name={}, email={}", userId, name, email)
    }
}
