package org.example.spring7restmvc.services.impl;

import org.example.spring7restmvc.exceptions.NotFoundException;
import org.example.spring7restmvc.mappers.CustomerMapper;
import org.example.spring7restmvc.model.CustomerDto;
import org.example.spring7restmvc.repositories.CustomerRepository;
import org.example.spring7restmvc.services.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public List<CustomerDto> listCustomer() {
        return customerRepository.findAll()
                                    .stream()
                                    .map(customerMapper::customerToCustomerDto)
                                    .toList();
    }

    @Override
    public CustomerDto getCustomerById(UUID customerId) {
        return customerRepository.findById(customerId)
                             .map(customerMapper::customerToCustomerDto)
                             .orElseThrow(NotFoundException::new);
    }

    @Override
    public CustomerDto save(CustomerDto customerDto) {
        return customerMapper.customerToCustomerDto(customerRepository.save(customerMapper.customerDtoToCustomer(customerDto)));
    }
}
