package org.example.spring7restmvc.mappers;

import org.example.spring7restmvc.entities.Beer;
import org.example.spring7restmvc.model.BeerDto;
import org.mapstruct.Mapper;

@Mapper
public interface BeerMapper {

    Beer beerDtoToBeer(BeerDto dto);

    BeerDto beerToBeerDto(Beer beer);
}
