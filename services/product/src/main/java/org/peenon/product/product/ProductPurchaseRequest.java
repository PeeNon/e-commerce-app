package org.peenon.product.product;

public record ProductPurchaseRequest(
        Integer productId,
        Integer quantity,
        Integer userId) {
}
