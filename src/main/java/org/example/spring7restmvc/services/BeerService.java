package org.example.spring7restmvc.services;

import org.example.spring7restmvc.model.BeerDto;

import java.util.List;
import java.util.UUID;

public interface BeerService {
    BeerDto getBeerById(UUID id);

    List<BeerDto> listBeers();

    BeerDto save(BeerDto beerDto);

    void updateBeerByID(UUID beerId, BeerDto beerDto);

    void deleteById(UUID beerId);

    void updateBeerPatchById(UUID beerId, BeerDto beerDto);
}
