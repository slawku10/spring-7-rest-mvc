package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.model.BeerDto;

import java.util.List;
import java.util.UUID;

public interface BeerRepository {

    BeerDto getBeerById(UUID id);

    List<BeerDto> listBeers();

    BeerDto save(BeerDto beerDto);

    void updateBeerById(UUID beerId, BeerDto beerDto);

    void deleteById(UUID beerId);

    void updateBeerPatchById(UUID beerId, BeerDto beerDto);
}
