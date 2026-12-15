package com.techdrop.orders.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {
    private Long productId;
    private String productName;
    private String customerName;
    private Integer quantity;
    private Double unitPrice;
}