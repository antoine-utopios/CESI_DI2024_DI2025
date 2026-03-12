package com.example.demotddapi.controllers;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import com.example.demotddapi.services.DogService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DogController.class)
class DogControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DogService dogService;

    @Test
    void getAllDogs_shouldReturn200_withListOfDogs() throws Exception {
        List<Dog> dogs = List.of(
                Dog.builder().name("Bernie").breed(DogBreed.LABRADOR).birthDate(new Date()).build(),
                Dog.builder().name("Max").breed(DogBreed.CHIHUAHUA).birthDate(new Date()).build()
        );

        when(dogService.findAll()).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void createNewDog_shouldReturn201_withCreatedDog() throws Exception {
        Dog requestBody = Dog.builder().name("Toto").breed(DogBreed.SHI_TZU).build();
        Dog responseBody = Dog.builder().id(UUID.randomUUID()).name("Toto").breed(DogBreed.SHI_TZU).build();

        when(dogService.create(any(Dog.class))).thenReturn(responseBody);

        mockMvc.perform(post("/api/dogs")
                        .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.name").value("Toto"))
                .andExpect(jsonPath("$.breed").value("SHI_TZU"));
    }

}