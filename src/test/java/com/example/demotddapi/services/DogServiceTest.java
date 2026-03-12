package com.example.demotddapi.services;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import com.example.demotddapi.repositories.DogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @Mock
    private DogRepository dogRepository;

    @InjectMocks
    private DogServiceImpl dogService;

    @Test
    void findAll_shouldReturnAllDogs() {
        List<Dog> dogs = List.of(
                Dog.builder().name("Bernie").breed(DogBreed.LABRADOR).birthDate(new Date()).build(),
                Dog.builder().name("Max").breed(DogBreed.CHIHUAHUA).birthDate(new Date()).build()
        );

        when(dogRepository.findAll()).thenReturn(dogs);

        List<Dog> result = dogService.findAll();

        assertThat(result).hasSize(2);
        verify(dogRepository).findAll();
    }

    @Test
    void createNewDog_shouldReturnANewDog() {
        Dog toSave = Dog.builder().name("Bernie").breed(DogBreed.LABRADOR).birthDate(new Date()).build();
        Dog savedDog = Dog.builder().id(UUID.randomUUID()).name("Bernie").breed(DogBreed.LABRADOR).birthDate(new Date()).build();

        when(dogRepository.save(any(Dog.class))).thenReturn(savedDog);

        Dog result = dogService.create(toSave);

        assertThat(result.getId()).isNotNull();
        assertThat(result.getName()).isEqualTo(savedDog.getName());
        assertThat(result.getBreed()).isEqualTo(savedDog.getBreed());
        assertThat(result.getBirthDate()).isEqualTo(savedDog.getBirthDate());
        verify(dogRepository).save();
    }

}