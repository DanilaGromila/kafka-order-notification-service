package by.melnik.notification_service.repository;

import by.melnik.notification_service.entity.Notification;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByOrderIdOrderByCreatedAtDesc(Long orderId);
}
