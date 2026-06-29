package by.melnik.common;

import java.time.LocalDateTime;

public record NotificationResponse(
        Long id,
        Long orderId,
        String customerEmail,
        OrderStatus status,
        String message,
        LocalDateTime createdAt
) {
}
