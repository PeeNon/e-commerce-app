package org.peenon.order.order;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.peenon.order.customer.CustomerClient;
import org.peenon.order.exception.BusinessException;
import org.peenon.order.kafka.OrderConfirmation;
import org.peenon.order.kafka.OrderProducer;
import org.peenon.order.orderline.OrderLineRequest;
import org.peenon.order.product.ProductClient;
import org.peenon.order.product.PurchaseRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class OrderService {
    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;

    public Integer createOrder(OrderRequest request) {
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

        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.amount(),
                        request.paymentMethod(),
                        customer,
                        request.products()
                )
        );

       return order.getId();
    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::fromOrder)
                .collect(Collectors.toList());
    }

    public OrderResponse findById(Integer orderId) {
        return repository.findById(orderId)
                .map(mapper::fromOrder)
                .orElseThrow(() -> new EntityNotFoundException("Cannot find order with id " + orderId));
    }
}
