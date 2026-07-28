package org.peenon.order.order;

import lombok.RequiredArgsConstructor;
import org.peenon.order.orderline.OrderLineMapper;
import org.peenon.order.orderline.OrderLineRepository;
import org.peenon.order.orderline.OrderLineRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderLineService {

    private final OrderLineRepository repository;
    private final OrderLineMapper mapper;

    public Integer saveOrderLine(OrderLineRequest request) {
        var orderLine = mapper.toOrderLine(request);
        return repository.save(orderLine).getId();
    }
}
