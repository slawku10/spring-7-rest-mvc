package org.example.spring7restmvc.services.impl;

import lombok.AllArgsConstructor;
import org.example.spring7restmvc.entities.Beer;
import org.example.spring7restmvc.exceptions.NotFoundException;
import org.example.spring7restmvc.mappers.BeerMapper;
import org.example.spring7restmvc.model.BeerDto;
import org.example.spring7restmvc.repositories.BeerRepository;
import org.example.spring7restmvc.services.BeerService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Primary
@AllArgsConstructor
public class BeerServiceImpl implements BeerService {

    private final BeerRepository beerRepository;
    private final BeerMapper beerMapper;

    @Override
    public BeerDto getBeerById(UUID id) {
        return beerRepository.findById(id)
                             .map(beerMapper::beerToBeerDto)
                             .orElseThrow(NotFoundException::new);
    }

    @Override
    public List<BeerDto> listBeers() {
        return beerRepository.findAll()
                             .stream()
                             .map(beerMapper::beerToBeerDto)
                             .toList();
    }

    @Override
    public BeerDto save(BeerDto beerDto) {
        return beerMapper.beerToBeerDto(beerRepository.save(beerMapper.beerDtoToBeer(beerDto)));
    }

    @Override
    public void updateBeerByID(UUID beerId, BeerDto beerDto) {
        beerRepository.save(beerRepository.findById(beerId)
                      .map(beer -> {
                          beer.setBeerName(beerDto.getBeerName());
                          beer.setBeerStyle(beerDto.getBeerStyle());
                          beer.setPrice(beerDto.getPrice());
                          beer.setUpc(beerDto.getUpc());
                          beer.setQuantityOnHand(beerDto.getQuantityOnHand());
                          //todo remove when Beer.updatedDate will be @ModifiedOn
                          beer.setUpdatedDate(LocalDateTime.now());

                          return beer;
                      }).orElseThrow(NotFoundException::new));
    }

    @Override
    public void deleteById(UUID beerId) {
        beerRepository.deleteById(beerId);
    }

    @Override
    public void updateBeerPatchById(UUID beerId, BeerDto beerDto) {
        Beer existing = beerRepository.findById(beerId).orElseThrow(NotFoundException::new);

        if (StringUtils.hasText(beerDto.getBeerName())){
            existing.setBeerName(beerDto.getBeerName());
        }

        if (beerDto.getBeerStyle() != null) {
            existing.setBeerStyle(beerDto.getBeerStyle());
        }

        if (beerDto.getPrice() != null) {
            existing.setPrice(beerDto.getPrice());
        }

        if (beerDto.getQuantityOnHand() != null){
            existing.setQuantityOnHand(beerDto.getQuantityOnHand());
        }

        if (StringUtils.hasText(beerDto.getUpc())) {
            existing.setUpc(beerDto.getUpc());
        }
    }
}
