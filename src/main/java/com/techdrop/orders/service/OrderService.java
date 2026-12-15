package com.techdrop.orders.service;

import com.techdrop.orders.dto.CreateOrderRequest;
import com.techdrop.orders.dto.OrderEventMessage;
import com.techdrop.orders.messaging.OrderProducer;
import com.techdrop.orders.model.Order;
import com.techdrop.orders.model.OrderStatus;
import com.techdrop.orders.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        double total = request.getUnitPrice() * request.getQuantity();

        Order order = Order.builder()
                .productId(request.getProductId())
                .productName(request.getProductName())
                .customerName(request.getCustomerName() != null && !request.getCustomerName().isBlank()
                        ? request.getCustomerName() : "Cliente FlashSale")
                .quantity(request.getQuantity())
                .unitPrice(request.getUnitPrice())
                .totalAmount(total)
                .status(OrderStatus.PENDING)
                .statusReason("Esperando validación de inventario...")
                .createdAt(LocalDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);

        OrderEventMessage eventMessage = OrderEventMessage.builder()
                .orderId(savedOrder.getId())
                .productId(savedOrder.getProductId())
                .productName(savedOrder.getProductName())
                .customerName(savedOrder.getCustomerName())
                .quantity(savedOrder.getQuantity())
                .unitPrice(savedOrder.getUnitPrice())
                .totalAmount(savedOrder.getTotalAmount())
                .status(savedOrder.getStatus().name())
                .build();

        // Delega el envío asíncrono a la capa messaging
        orderProducer.sendOrderCreatedEvent(eventMessage);

        return savedOrder;
    }

    @Transactional
    public void updateOrderStatus(Long orderId, String newStatus, String reason) {
        orderRepository.findById(orderId).ifPresentOrElse(order -> {
            order.setStatus(OrderStatus.valueOf(newStatus));
            order.setStatusReason(reason);
            orderRepository.save(order);
            log.info("Orden #{} actualizada a estado {} ({})", orderId, newStatus, reason);
        }, () -> log.warn("No se encontró la orden #{} para actualizar estado", orderId));
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }
}