package org.peenon.customer.customer;

import ch.qos.logback.core.util.StringUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.peenon.customer.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerMapper mapper;


    public String createCustomer(CustomerRequest request) {
        var customer = repository.save(mapper.toCustomer(request));
        return customer.getId();
    }

    public void updateCustomer(@Valid CustomerRequest request) {
        var customer = repository.findById(request.id())
                .orElseThrow(() -> new CustomerNotFoundException(
                        String.format("Customer with id %s not found", request.id())
                ));
        mergeCustomer(customer, request);
        repository.save(customer);
    }

    private void mergeCustomer(Customer customer, @Valid CustomerRequest request) {
        if (!StringUtil.isNullOrEmpty(request.firstName())) {
            customer.setFirstName(request.firstName());
        }
        if (!StringUtil.isNullOrEmpty(request.lastName())) {
            customer.setLastName(request.lastName());
        }
        if (!StringUtil.isNullOrEmpty(request.email())) {
            customer.setEmail(request.email());
        }
        if (request.address() != null) {
            customer.setAddress(request.address());
        }
    }

    public List<CustomerResponse> getAllCustomers() {
        return repository.findAll().stream()
                .map(mapper::toCustomerResponse)
                .toList();
    }

    public boolean existsById(String customerId) {
        return repository.findById(customerId).isPresent();
    }

    public CustomerResponse getCustomerById(String customerId) {
        var customer = repository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(
                        String.format("Customer with id %s not found", customerId)
                ));
        return mapper.toCustomerResponse(customer);
    }

    public void deleteCustomer(String customerId) {

    }
}
