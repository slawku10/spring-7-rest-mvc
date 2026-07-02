package org.example.spring7restmvc.mappers;

import org.example.spring7restmvc.entities.Customer;
import org.example.spring7restmvc.model.CustomerDto;
import org.mapstruct.Mapper;

@Mapper
public interface CustomerMapper {
    Customer customerDtoToCustomer(CustomerDto dto);

    CustomerDto customerToCustomerDto(Customer customer);
}
