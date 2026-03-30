package com.example.SpringEcom.model.dto;

import java.util.List;

public record OrderRequest(
        String CustomerName,
        String email,
        List<OrderItemRequest> items
) {
}
