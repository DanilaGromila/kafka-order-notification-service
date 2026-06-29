package by.melnik.order_service.controller.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(
        @Email @NotBlank String customerEmail
) {
}
