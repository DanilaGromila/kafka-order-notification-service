package by.melnik.common;

public record OrderStatusChangedEvent(
        Long orderId,
        String customerEmail,
        OrderStatus status
) {
}
