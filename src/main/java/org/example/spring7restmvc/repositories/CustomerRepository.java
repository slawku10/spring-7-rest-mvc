package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.model.CustomerDto;

import java.util.List;
import java.util.UUID;

public interface CustomerRepository  {
    List<CustomerDto> listCustomer();

    CustomerDto getCustomerById(UUID customerId);

    CustomerDto save(CustomerDto customerDto);
}
