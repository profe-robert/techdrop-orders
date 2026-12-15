package com.techdrop.orders.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.created-queue}")
    private String createdQueueName;

    @Value("${app.rabbitmq.created-routing-key}")
    private String createdRoutingKey;

    @Value("${app.rabbitmq.status-queue}")
    private String statusQueueName;

    @Value("${app.rabbitmq.status-routing-key}")
    private String statusRoutingKey;

    @Value("${app.rabbitmq.dlx-exchange}")
    private String dlxExchangeName;

    @Value("${app.rabbitmq.dlq-queue}")
    private String dlqQueueName;

    /**
     * Serializador JSON (Jackson 3 en Spring Boot 4.2) para enviar y recibir DTOs.
     * Ya configurado para que los mensajes sean legibles en la consola de RabbitMQ.
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    // =========================================================================
    // TODO [OBJETIVO 1 y 3 - Estudiante]:
    // 1. Declarar el TopicExchange principal (exchangeName).
    // 2. Declarar el DirectExchange de Dead Letter (dlxExchangeName) y la cola
    //    orders.dlq (dlqQueueName) con su respectivo Binding.
    // 3. Declarar la cola orders.created.queue (createdQueueName) configurando
    //    los argumentos 'x-dead-letter-exchange' y 'x-dead-letter-routing-key'
    //    apuntando a la DLQ, y vincularla con createdRoutingKey.
    // 4. Declarar la cola orders.status.queue (statusQueueName) y vincularla
    //    al TopicExchange principal usando statusRoutingKey ('order.status.*').
    // =========================================================================

}