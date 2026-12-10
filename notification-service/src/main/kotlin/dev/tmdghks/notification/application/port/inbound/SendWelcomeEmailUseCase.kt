package dev.tmdghks.notification.application.port.inbound

interface SendWelcomeEmailUseCase {
    fun send(userId: String, name: String, email: String)
}
