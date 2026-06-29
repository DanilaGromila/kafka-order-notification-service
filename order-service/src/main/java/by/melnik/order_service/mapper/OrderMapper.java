package by.melnik.order_service.mapper;

import by.melnik.common.NotificationResponse;
import by.melnik.common.OrderStatusChangedEvent;
import by.melnik.order_service.controller.request.CreateOrderRequest;
import by.melnik.order_service.controller.response.OrderDetailsResponse;
import by.melnik.order_service.controller.response.OrderResponse;
import by.melnik.order_service.entity.Order;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toResponse(Order order);

    List<OrderResponse> toResponses(List<Order> orders);

    @Mapping(target = "id", source = "order.id")
    @Mapping(target = "customerEmail", source = "order.customerEmail")
    @Mapping(target = "status", source = "order.status")
    @Mapping(target = "createdAt", source = "order.createdAt")
    @Mapping(target = "updatedAt", source = "order.updatedAt")
    @Mapping(target = "notifications", source = "notifications")
    OrderDetailsResponse toDetailsResponse(Order order, List<NotificationResponse> notifications);

    Order toEntity(CreateOrderRequest request);

    @Mapping(target = "orderId", source = "id")
    OrderStatusChangedEvent toOrderStatusChangedEvent(Order order);
}
