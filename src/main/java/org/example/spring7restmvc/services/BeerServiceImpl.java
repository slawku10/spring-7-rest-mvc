package org.example.spring7restmvc.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.spring7restmvc.repositories.BeerRepository;
import org.example.spring7restmvc.model.BeerDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class BeerServiceImpl implements BeerService {
    private final BeerRepository beerRepository;

    @Override
    public BeerDto getBeerById(UUID id) {
        log.debug("Get Beer by Id - in service");

        return beerRepository.getBeerById(id);
    }

    @Override
    public List<BeerDto> listBeers() {
        return beerRepository.listBeers();
    }

    @Override
    public BeerDto save(BeerDto beerDto) {
        return beerRepository.save(BeerDto.builder()
                                          .id(UUID.randomUUID())
                                          .version(1)
                                          .beerName(beerDto.getBeerName())
                                          .beerStyle(beerDto.getBeerStyle())
                                          .upc(beerDto.getUpc())
                                          .quantityOnHand(beerDto.getQuantityOnHand())
                                          .price(beerDto.getPrice())
                                          .createdDate(LocalDateTime.now())
                                          .updatedDate(LocalDateTime.now())
                                          .build());
    }

    @Override
    public void updateBeerByID(UUID beerId, BeerDto beerDto) {
        beerRepository.updateBeerById(beerId, beerDto);
    }

    @Override
    public void deleteById(UUID beerId) {
        beerRepository.deleteById(beerId);
    }

    @Override
    public void updateBeerPatchById(UUID beerId, BeerDto beerDto) {
        beerRepository.updateBeerPatchById(beerId, beerDto);
    }
}
