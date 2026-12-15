package com.techdrop.orders.messaging;

import com.techdrop.orders.dto.OrderEventMessage;
import com.techdrop.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderStatusConsumer {

    private final OrderService orderService;

    // =========================================================================
    // TODO [OBJETIVO 2C - Estudiante]:
    // Anotar este método con @RabbitListener(queues = "${app.rabbitmq.status-queue}")
    // para recibir la respuesta desde inventory-analytics-service y actualizar
    // el estado de la orden llamando a:
    // orderService.updateOrderStatus(message.getOrderId(), message.getStatus(), message.getReason());
    // =========================================================================
    public void handleOrderStatusUpdate(OrderEventMessage message) {
        log.info("Recibida actualización de estado para orden #{}: {}", message.getOrderId(), message.getStatus());
        orderService.updateOrderStatus(message.getOrderId(), message.getStatus(), message.getReason());
    }
}