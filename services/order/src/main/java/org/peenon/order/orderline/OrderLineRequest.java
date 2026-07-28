package org.peenon.order.orderline;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderLineRequest(
        Integer id,
        Integer orderId,
        @NotNull(message = "Product ID is required")
        Integer productId,
        @Positive(message = "Product quantity should be positive")
        double quantity) {
}
