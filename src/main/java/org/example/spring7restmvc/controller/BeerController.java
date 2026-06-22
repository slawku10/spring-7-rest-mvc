package org.example.spring7restmvc.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.spring7restmvc.model.BeerDto;
import org.example.spring7restmvc.services.BeerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@Controller
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/beer")
public class BeerController {
    private final BeerService beerService;

    @PatchMapping("/{beerId}")
    public ResponseEntity updateBeerPatchById(@PathVariable("beerId") UUID beerId, BeerDto beerDto) {

        beerService.updateBeerPatchById(beerId, beerDto);

        ResponseEntity responseEntity = new ResponseEntity(HttpStatus.NO_CONTENT);
        return responseEntity;
    }

    @DeleteMapping("{beerId}")
    public ResponseEntity deleteById(@PathVariable("beerId") UUID beerId) {
        beerService.deleteById(beerId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{beerId}")
    public ResponseEntity updateById(@PathVariable("beerId") UUID beerId, @RequestBody BeerDto beerDto) {

        beerService.updateBeerByID(beerId, beerDto);

        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    ResponseEntity<BeerDto> saveBeer(@RequestBody BeerDto beerDto) {
        BeerDto beerDtoSaved = beerService.save(beerDto);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping()
    public List<BeerDto> listBeers() {
        return beerService.listBeers();
    }

    @GetMapping("/{beerId}")
    public BeerDto getBeerById(@PathVariable("beerId") UUID beerId) {
        log.debug("Get Beer by Id - in controller");

        return beerService.getBeerById(beerId);
    }
}
