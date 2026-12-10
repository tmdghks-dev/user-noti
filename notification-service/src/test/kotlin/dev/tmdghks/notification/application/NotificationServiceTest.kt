package dev.tmdghks.notification.application

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.boot.test.system.CapturedOutput
import org.springframework.boot.test.system.OutputCaptureExtension
import kotlin.test.assertContains

@ExtendWith(OutputCaptureExtension::class)
class NotificationServiceTest {

    @Test
    fun `이메일 발송 완료 로그를 남긴다`(output: CapturedOutput) {
        NotificationService().send("u1", "홍길동", "hong@test.com")

        assertContains(output.out, "이메일 발송 완료")
        assertContains(output.out, "hong@test.com")
    }
}
