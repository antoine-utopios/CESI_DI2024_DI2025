package com.example.demotddapi.repositories;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DogRepositoryTest {

    @Autowired
    private DogRepository dogRepository;

    private Dog toto;
    private Dog bernie;

    @BeforeEach
    void setUp() {
        dogRepository.deleteAll();

        toto = Dog.builder()
                .id(UUID.randomUUID())
                .name("Toto")
                .breed(DogBreed.CHIHUAHUA)
                .birthDate(new Date())
                .build();

        bernie = Dog.builder()
                .id(UUID.randomUUID())
                .name("Bernie")
                .breed(DogBreed.LABRADOR)
                .birthDate(new Date())
                .build();

        dogRepository.save(toto);
        dogRepository.save(bernie);
    }

    @Test
    void findAll_shouldReturnAllDogs() {
        List<Dog> dogs = dogRepository.findAll();
        assertEquals(dogs.size(), 2);
    }

    @Test
    void saveNewDog_ShouldAddItToTheListing() {
        Dog savedDog = dogRepository.save(Dog.builder().name("Test").breed(DogBreed.UNKNOWN).birthDate(new Date()).build());

        List<Dog> dogs = dogRepository.findAll();
        assertThat(savedDog.getId()).isNotNull();
        assertThat(dogs).hasSize(3);
    }



}