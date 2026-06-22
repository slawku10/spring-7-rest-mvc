package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.model.CustomerDto;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;

@Repository
@Profile("memoryRepository")
public class CustomerInMemoryRepository implements CustomerRepository {
    private static CustomerDto customerDto1 = CustomerDto.builder()
                                                         .id(UUID.randomUUID())
                                                         .customerName("Customer1")
                                                         .version(1)
                                                         .createdDate(LocalDateTime.now())
                                                         .lastModifiedDate(LocalDateTime.now())
                                                         .build();

    private static CustomerDto customerDto2 = CustomerDto.builder()
                                                         .id(UUID.randomUUID())
                                                         .customerName("customer2")
                                                         .version(1)
                                                         .createdDate(LocalDateTime.now())
                                                         .lastModifiedDate(LocalDateTime.now())
                                                         .build();

    private static CustomerDto customerDto3 = CustomerDto.builder()
                                                         .id(UUID.randomUUID())
                                                         .customerName("customer3")
                                                         .version(1)
                                                         .createdDate(LocalDateTime.now())
                                                         .lastModifiedDate(LocalDateTime.now())
                                                         .build();

    private Map<UUID, CustomerDto> customerMap = new HashMap<>(Map.of(
            customerDto1.getId(), customerDto1,
            customerDto2.getId(), customerDto2,
            customerDto3.getId(), customerDto3));


    @Override
    public List<CustomerDto> listCustomer() {
        return new ArrayList<CustomerDto>(customerMap.values());
    }

    @Override
    public CustomerDto getCustomerById(UUID customerId) {
        return customerMap.get(customerId);
    }

    @Override
    public CustomerDto save(CustomerDto customerDto) {
        return customerMap.put(customerDto.getId(), customerDto);
    }
}
