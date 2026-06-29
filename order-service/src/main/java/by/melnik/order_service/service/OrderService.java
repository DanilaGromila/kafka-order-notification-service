package by.melnik.order_service.service;

import by.melnik.common.NotificationResponse;
import by.melnik.common.OrderStatusChangedEvent;
import by.melnik.order_service.client.NotificationClient;
import by.melnik.order_service.controller.request.CreateOrderRequest;
import by.melnik.order_service.controller.request.UpdateOrderStatusRequest;
import by.melnik.order_service.controller.response.OrderDetailsResponse;
import by.melnik.order_service.controller.response.OrderResponse;
import by.melnik.order_service.entity.Order;
import by.melnik.order_service.exception.OrderNotFoundException;
import by.melnik.order_service.kafka.OrderEventPublisher;
import by.melnik.order_service.mapper.OrderMapper;
import by.melnik.order_service.repository.OrderRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher eventPublisher;
    private final OrderMapper orderMapper;
    private final NotificationClient notificationClient;

    @Transactional
    public OrderResponse create(CreateOrderRequest request) {
        Order savedOrder = orderRepository.save(orderMapper.toEntity(request));
        publishStatusChangedEvent(savedOrder);
        return orderMapper.toResponse(savedOrder);
    }

    @Transactional
    public OrderResponse updateStatus(Long orderId, UpdateOrderStatusRequest request) {
        Order order = findEntityById(orderId);
        order.updateStatus(request.status());
        Order savedOrder = orderRepository.save(order);
        publishStatusChangedEvent(savedOrder);
        return orderMapper.toResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return orderMapper.toResponses(orderRepository.findAll());
    }

    @Transactional(readOnly = true)
    public OrderDetailsResponse findById(Long orderId) {
        Order order = findEntityById(orderId);
        List<NotificationResponse> notifications = notificationClient.findByOrderId(orderId);
        return orderMapper.toDetailsResponse(order, notifications);
    }

    private Order findEntityById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    private void publishStatusChangedEvent(Order order) {
        OrderStatusChangedEvent event = orderMapper.toOrderStatusChangedEvent(order);
        eventPublisher.publish(event);
    }
}
