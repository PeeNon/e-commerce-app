package org.peenon.order.order;


import lombok.RequiredArgsConstructor;
import org.peenon.order.customer.CustomerClient;
import org.peenon.order.exception.BusinessException;
import org.peenon.order.orderline.OrderLineRequest;
import org.peenon.order.product.ProductClient;
import org.peenon.order.product.PurchaseRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class OrderService {
    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;

    public Order createOrder(OrderRequest request) {
        // check the customer --> OpenFeign
        var customer = customerClient.getCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order:: No customer with customer id " + request.customerId()));
        // purchase the products ---> product-ms (RestTemplate)
        this.productClient.purchaseProducts(request.products());
        var order = this.repository.save(mapper.toOrder(request));

        for (PurchaseRequest purchaseRequest: request.products()) {
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );
        }

        // TODO start payment process

        // TODO send the order confirmation ---> notification-ms (kafka)

       return null;
    }
}
