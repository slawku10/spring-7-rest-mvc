package org.example.spring7restmvc.controller;

import org.example.spring7restmvc.model.BeerDto;
import org.example.spring7restmvc.model.BeerStyle;
import org.example.spring7restmvc.model.CustomerDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public interface TestData {
    BeerDto BEER_DTO_1 =
            BeerDto.builder()
                   .beerName("Galaxy Cat")
                   .beerStyle(BeerStyle.PALE_ALE)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    BeerDto BEER_DTO_2 =
            BeerDto.builder()
                   .beerName("Crank")
                   .beerStyle(BeerStyle.ALE)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    BeerDto BEER_DTO_3 =
            BeerDto.builder()
                   .beerName("Lech")
                   .beerStyle(BeerStyle.IPA)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    Map<UUID, BeerDto> beerMap = new HashMap<>(Map.of(
            BEER_DTO_1.getId(), BEER_DTO_1,
            BEER_DTO_2.getId(), BEER_DTO_2,
            BEER_DTO_3.getId(), BEER_DTO_3));

    CustomerDto customerDto1 = CustomerDto.builder()
                                          .customerName("Customer1")
                                          .createdDate(LocalDateTime.now())
                                          .lastModifiedDate(LocalDateTime.now())
                                          .build();

    CustomerDto customerDto2 = CustomerDto.builder()
                                          .customerName("customer2")
                                          .createdDate(LocalDateTime.now())
                                          .lastModifiedDate(LocalDateTime.now())
                                          .build();

    CustomerDto customerDto3 = CustomerDto.builder()
                                          .customerName("customer3")
                                          .createdDate(LocalDateTime.now())
                                          .lastModifiedDate(LocalDateTime.now())
                                          .build();

    Map<UUID, CustomerDto> customerMap = new HashMap<>(Map.of(
            customerDto1.getId(), customerDto1,
            customerDto2.getId(), customerDto2,
            customerDto3.getId(), customerDto3));
}
