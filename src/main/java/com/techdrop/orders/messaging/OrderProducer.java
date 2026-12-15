package com.techdrop.orders.messaging;

import com.techdrop.orders.dto.OrderEventMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.created-routing-key}")
    private String createdRoutingKey;

    public void sendOrderCreatedEvent(OrderEventMessage message) {
        // =====================================================================
        // TODO [OBJETIVO 2A - Estudiante]:
        // Publicar 'message' hacia RabbitMQ usando rabbitTemplate.convertAndSend(...)
        // enviándolo a 'exchangeName' con la routing key 'createdRoutingKey'.
        // =====================================================================
        log.warn("[PENDIENTE IMPLEMENTAR] OrderProducer no envió la orden #{} a RabbitMQ", message.getOrderId());
    }
}