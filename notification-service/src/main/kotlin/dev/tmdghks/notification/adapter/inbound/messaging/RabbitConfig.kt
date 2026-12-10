package dev.tmdghks.notification.adapter.inbound.messaging

import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.TopicExchange
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitConfig {
    @Bean
    fun userExchange() = TopicExchange(EXCHANGE)

    @Bean
    fun userCreatedQueue() = Queue(QUEUE)

    @Bean
    fun userCreatedBinding(userCreatedQueue: Queue, userExchange: TopicExchange): Binding =
        BindingBuilder.bind(userCreatedQueue).to(userExchange).with(ROUTING_KEY)

    @Bean
    fun messageConverter(objectMapper: ObjectMapper) = Jackson2JsonMessageConverter(objectMapper)

    companion object {
        const val EXCHANGE = "user.exchange"
        const val QUEUE = "notification.user-created"
        const val ROUTING_KEY = "user.created.v1"
    }
}
