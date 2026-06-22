package org.example.spring7restmvc.services;

import org.example.spring7restmvc.model.CustomerDto;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    List<CustomerDto> listCustomer();

    CustomerDto getCustomerById(UUID customerId);

    CustomerDto save(CustomerDto customerDto);
}
