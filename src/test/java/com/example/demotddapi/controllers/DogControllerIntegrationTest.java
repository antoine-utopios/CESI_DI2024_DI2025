package com.example.demotddapi.controllers;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class DogControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllDogs_shouldReturn200_withListOfDogs() throws Exception {
        List<Dog> dogs = List.of(
                Dog.builder().name("Bernie").breed(DogBreed.LABRADOR).birthDate(new Date()).build(),
                Dog.builder().name("Max").breed(DogBreed.CHIHUAHUA).birthDate(new Date()).build()
        );


        mockMvc.perform(get("/api/dogs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
