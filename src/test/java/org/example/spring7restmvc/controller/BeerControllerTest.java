package org.example.spring7restmvc.controller;

import org.example.spring7restmvc.repositories.BeerInMemoryRepository;
import org.example.spring7restmvc.model.BeerDto;
import org.example.spring7restmvc.services.BeerService;
import org.example.spring7restmvc.services.BeerServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BeerController.class)
class BeerControllerTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    BeerService beerService;

    BeerService beerServiceImpl = new BeerServiceImpl(new BeerInMemoryRepository());

    @Test
    void getBeerById() throws Exception {
        BeerDto beerDto = beerServiceImpl.listBeers()
                                         .getFirst();
        given(beerService.getBeerById(any(UUID.class))).willReturn(beerDto);

        mockMvc.perform(get("/api/v1/beer/" + beerDto.getId())
                                                          .accept(MediaType.APPLICATION_JSON))
                                                  .andExpect(status().isOk())
                                                  .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                                                  .andExpect(content().json(objectMapper.writeValueAsString(beerDto)));

    }
}