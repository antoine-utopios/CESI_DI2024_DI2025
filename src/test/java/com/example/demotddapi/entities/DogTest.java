package com.example.demotddapi.entities;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DogTest {

    @Test
    void builder_shouldCreateADog_withFields() {
        UUID newId = UUID.randomUUID();
        Date date = new Date();

        Dog createdDog = Dog
                .builder()
                .id(newId)
                .name("Toto")
                .breed(DogBreed.LABRADOR)
                .birthDate(date)
                .build();

        assertEquals(createdDog.getId(), newId);
        assertEquals(createdDog.getBreed(), DogBreed.LABRADOR);
        assertEquals(createdDog.getName(), "Toto");
        assertEquals(createdDog.getBirthDate(), date);
    }
}