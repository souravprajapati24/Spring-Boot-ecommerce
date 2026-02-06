package com.sourav.springecom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
