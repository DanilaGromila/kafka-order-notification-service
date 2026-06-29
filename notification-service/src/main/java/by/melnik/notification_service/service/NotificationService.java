package by.melnik.notification_service.service;

import by.melnik.common.OrderStatusChangedEvent;
import by.melnik.common.NotificationResponse;
import by.melnik.notification_service.entity.Notification;
import by.melnik.notification_service.mapper.NotificationMapper;
import by.melnik.notification_service.repository.NotificationRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Transactional
    public void create(OrderStatusChangedEvent event) {
        Notification notification = notificationMapper.toEntity(event);
        notificationRepository.save(notification);
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> findAll() {
        return notificationMapper.toResponses(notificationRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<NotificationResponse> findByOrderId(Long orderId) {
        return notificationMapper.toResponses(notificationRepository.findByOrderIdOrderByCreatedAtDesc(orderId));
    }
}
