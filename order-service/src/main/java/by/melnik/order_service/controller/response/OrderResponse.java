package by.melnik.order_service.controller.response;

import by.melnik.common.OrderStatus;
import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        String customerEmail,
        OrderStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
