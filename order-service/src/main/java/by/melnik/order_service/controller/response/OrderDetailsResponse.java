package by.melnik.order_service.controller.response;

import by.melnik.common.NotificationResponse;
import by.melnik.common.OrderStatus;
import java.time.LocalDateTime;
import java.util.List;

public record OrderDetailsResponse(
        Long id,
        String customerEmail,
        OrderStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<NotificationResponse> notifications
) {
}
