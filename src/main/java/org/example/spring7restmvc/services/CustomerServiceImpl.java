package org.example.spring7restmvc.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.spring7restmvc.repositories.CustomerRepository;
import org.example.spring7restmvc.model.CustomerDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public List<CustomerDto> listCustomer() {
        return customerRepository.listCustomer();
    }

    @Override
    public CustomerDto getCustomerById(UUID customerId) {
        return customerRepository.getCustomerById(customerId);
    }

    @Override
    public CustomerDto save(CustomerDto customerDto) {
        return customerRepository.save(CustomerDto.builder()
                                                  .id(UUID.randomUUID())
                                                  .customerName(customerDto.getCustomerName())
                                                  .version(1)
                                                  .createdDate(LocalDateTime.now())
                                                  .lastModifiedDate(LocalDateTime.now())
                                                  .build());
    }
}
