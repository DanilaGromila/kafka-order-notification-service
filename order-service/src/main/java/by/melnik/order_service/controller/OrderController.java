package by.melnik.order_service.controller;

import by.melnik.order_service.controller.request.CreateOrderRequest;
import by.melnik.order_service.controller.request.UpdateOrderStatusRequest;
import by.melnik.order_service.controller.response.OrderDetailsResponse;
import by.melnik.order_service.controller.response.OrderResponse;
import by.melnik.order_service.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management endpoints")
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Create a new order")
    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        OrderResponse response = orderService.create(request);
        return ResponseEntity
                .created(URI.create("/api/orders/" + response.id()))
                .body(response);
    }

    @Operation(summary = "Update order status and publish Kafka event")
    @PatchMapping("/{orderId}/status")
    public OrderResponse updateStatus(
            @PathVariable Long orderId,
            @Valid @RequestBody UpdateOrderStatusRequest request
    ) {
        return orderService.updateStatus(orderId, request);
    }

    @Operation(summary = "Get all orders")
    @GetMapping
    public List<OrderResponse> findAll() {
        return orderService.findAll();
    }

    @Operation(summary = "Get order by id with notifications")
    @GetMapping("/{orderId}")
    public OrderDetailsResponse findById(@PathVariable Long orderId) {
        return orderService.findById(orderId);
    }
}
