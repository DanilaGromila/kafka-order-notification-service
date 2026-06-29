package by.melnik.order_service.client;

import java.util.List;

import by.melnik.common.NotificationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class NotificationClient {

    private static final ParameterizedTypeReference<List<NotificationResponse>> NOTIFICATION_LIST_TYPE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

    public NotificationClient(
            RestClient.Builder restClientBuilder,
            @Value("${app.clients.notification-service.base-url}") String notificationServiceBaseUrl
    ) {
        this.restClient = restClientBuilder
                .baseUrl(notificationServiceBaseUrl)
                .build();
    }

    public List<NotificationResponse> findByOrderId(Long orderId) {
        List<NotificationResponse> notifications = restClient.get()
                .uri("/api/notifications/orders/{orderId}", orderId)
                .retrieve()
                .body(NOTIFICATION_LIST_TYPE);

        return notifications == null ? List.of() : notifications;
    }
}
