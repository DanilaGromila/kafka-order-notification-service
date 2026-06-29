package by.melnik.notification_service.mapper;

import by.melnik.common.OrderStatusChangedEvent;
import by.melnik.notification_service.entity.Notification;
import by.melnik.common.NotificationResponse;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    @Mapping(target = "createdAt", source = "createdAt")
    NotificationResponse toResponse(Notification notification);

    List<NotificationResponse> toResponses(List<Notification> notifications);

    @Mapping(target = "message", expression = "java(toMessage(event))")
    Notification toEntity(OrderStatusChangedEvent event);

    default String toMessage(OrderStatusChangedEvent event) {
        return "Order#%d status changed to %s".formatted(event.orderId(), event.status());
    }
}
