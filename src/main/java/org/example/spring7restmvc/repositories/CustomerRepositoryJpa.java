package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.entities.Customer;
import org.example.spring7restmvc.model.CustomerDto;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@Profile("jpa")
public interface CustomerRepositoryJpa  extends JpaRepository<Customer, UUID>, CustomerRepository {
    List<CustomerDto> listCustomer();

    CustomerDto getCustomerById(UUID customerId);

    CustomerDto save(CustomerDto customerDto);
}
