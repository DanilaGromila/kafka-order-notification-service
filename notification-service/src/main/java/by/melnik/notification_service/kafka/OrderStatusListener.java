package by.melnik.notification_service.kafka;

import by.melnik.common.OrderStatusChangedEvent;
import by.melnik.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderStatusListener {

    private final NotificationService notificationService;

    @KafkaListener(topics = "${app.kafka.order-status-topic.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void handle(OrderStatusChangedEvent event) {
        notificationService.create(event);
    }
}
