package by.melnik.order_service.kafka;

import by.melnik.common.OrderStatusChangedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final KafkaTemplate<String, OrderStatusChangedEvent> kafkaTemplate;

    @Value("${app.kafka.order-status-topic.name}")
    private String topicName;

    public void publish(OrderStatusChangedEvent event) {
        kafkaTemplate.send(topicName, event.orderId().toString(), event);
    }
}
