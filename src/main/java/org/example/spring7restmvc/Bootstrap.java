package org.example.spring7restmvc;

import lombok.AllArgsConstructor;
import org.example.spring7restmvc.entities.Beer;
import org.example.spring7restmvc.entities.Customer;
import org.example.spring7restmvc.model.BeerStyle;
import org.example.spring7restmvc.repositories.BeerRepository;
import org.example.spring7restmvc.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@AllArgsConstructor
public class Bootstrap implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final BeerRepository beerRepository;

    @Override
    public void run(String... args) throws Exception {
        loadBeerData();
        loadCustomerData();

    }

    private void loadCustomerData() {
        if (customerRepository.count() > 0) {
            return;
        }
        customerRepository.save(Customer.builder()
                                        .customerName("Customer1")
                                        .build());

        customerRepository.save(Customer.builder()
                                        .customerName("customer2")
                                        .build());

        customerRepository.save(Customer.builder()
                                        .customerName("customer3")
                                        .build());
    }

    private void loadBeerData() {
        if (beerRepository.count() > 0) {
            return;
        }

        beerRepository.save(
                Beer.builder()
                    .beerName("Galaxy Cat")
                    .beerStyle(BeerStyle.PALE_ALE)
                    .upc("123456")
                    .price(new BigDecimal("12.99"))
                    .quantityOnHand(122)
                    .build());

        beerRepository.save(Beer.builder()
                                .beerName("Crank")
                                .beerStyle(BeerStyle.ALE)
                                .upc("123456")
                                .price(new BigDecimal("12.99"))
                                .quantityOnHand(122)
                                .build());

        beerRepository.save(Beer.builder()
                                .beerName("Lech")
                                .beerStyle(BeerStyle.IPA)
                                .upc("123456")
                                .price(new BigDecimal("12.99"))
                                .quantityOnHand(122)
                                .build());
    }
}
