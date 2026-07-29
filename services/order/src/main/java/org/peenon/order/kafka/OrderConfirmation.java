package org.peenon.order.kafka;

import org.peenon.order.customer.CustomerResponse;
import org.peenon.order.order.PaymentMethod;
import org.peenon.order.product.PurchaseRequest;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseRequest> products
) {
}
