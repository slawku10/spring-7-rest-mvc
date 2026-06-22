package org.example.spring7restmvc.repositories;

import org.example.spring7restmvc.model.BeerDto;
import org.example.spring7restmvc.model.BeerStyle;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Repository
@Profile("memoryRepository")
public class BeerInMemoryRepository implements BeerRepository {
    private static final BeerDto BEER_DTO_1 =
            BeerDto.builder()
                   .id(UUID.randomUUID())
                   .version(1)
                   .beerName("Galaxy Cat")
                   .beerStyle(BeerStyle.PALE_ALE)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    private static final BeerDto BEER_DTO_2 =
            BeerDto.builder()
                   .id(UUID.randomUUID())
                   .version(1)
                   .beerName("Crank")
                   .beerStyle(BeerStyle.ALE)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    private static final BeerDto BEER_DTO_3 =
            BeerDto.builder()
                   .id(UUID.randomUUID())
                   .version(1)
                   .beerName("Lech")
                   .beerStyle(BeerStyle.IPA)
                   .upc("123456")
                   .price(new BigDecimal("12.99"))
                   .quantityOnHand(122)
                   .createdDate(LocalDateTime.now())
                   .updatedDate(LocalDateTime.now())
                   .build();

    private static final Map<UUID, BeerDto> beerMap = new HashMap<>(Map.of(
            BEER_DTO_1.getId(), BEER_DTO_1,
            BEER_DTO_2.getId(), BEER_DTO_2,
            BEER_DTO_3.getId(), BEER_DTO_3));

    @Override
    public BeerDto getBeerById(UUID id) {
        return beerMap.get(id);
    }

    @Override
    public List<BeerDto> listBeers() {
        return new ArrayList<>(beerMap.values());
    }

    @Override
    public BeerDto save(BeerDto beerDto) {
        beerMap.put(beerDto.getId(), beerDto);

        return beerMap.get(beerDto.getId());
    }

    @Override
    public void updateBeerById(UUID beerId, BeerDto beerDto) {
        BeerDto existingBeerDto = Objects.requireNonNull(beerMap.get(beerId), "Doesn't exists beer with id: " + beerId);

        existingBeerDto.setBeerName(beerDto.getBeerName());
        existingBeerDto.setPrice(beerDto.getPrice());
        existingBeerDto.setUpc(beerDto.getUpc());
        existingBeerDto.setQuantityOnHand(beerDto.getQuantityOnHand());
        existingBeerDto.setVersion(existingBeerDto.getVersion() + 1);
        existingBeerDto.setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public void deleteById(UUID beerId) {
        beerMap.remove(beerId);
    }

    @Override
    public void updateBeerPatchById(UUID beerId, BeerDto beerDto) {
        BeerDto existing = beerMap.get(beerId);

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
        existing.setVersion(existing.getVersion() + 1);
        existing.setUpdatedDate(LocalDateTime.now());
    }
}
