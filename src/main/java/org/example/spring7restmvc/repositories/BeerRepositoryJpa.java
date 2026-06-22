package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.entities.Beer;
import org.example.spring7restmvc.model.BeerDto;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;


@Repository
@Profile("jpa")
public interface BeerRepositoryJpa extends JpaRepository<Beer, UUID>, BeerRepository {

    BeerDto getBeerById(UUID id);

    List<BeerDto> listBeers();

    BeerDto save(BeerDto beerDto);

    void updateBeerById(UUID beerId, BeerDto beerDto);

    void deleteById(UUID beerId);

    void updateBeerPatchById(UUID beerId, BeerDto beerDto);
}
