package com.example.unittestapi.entities;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class DogTest {

    // ── Builder ────────────────────────────────────────────────────────────────

    @Test
    void builder_shouldCreateDog_withAllFields() {
        UUID id = UUID.randomUUID();
        Date birthDate = new Date();

        Dog dog = Dog.builder()
                .id(id)
                .name("Rex")
                .breed(DogBreed.LABRADOR)
                .birthDate(birthDate)
                .build();

        assertThat(dog.getId()).isEqualTo(id);
        assertThat(dog.getName()).isEqualTo("Rex");
        assertThat(dog.getBreed()).isEqualTo(DogBreed.LABRADOR);
        assertThat(dog.getBirthDate()).isEqualTo(birthDate);
    }

    @Test
    void builder_shouldCreateDog_withoutOptionalFields() {
        Dog dog = Dog.builder()
                .name("Rex")
                .breed(DogBreed.LABRADOR)
                .build();

        assertThat(dog.getName()).isEqualTo("Rex");
        assertThat(dog.getId()).isNull();
        assertThat(dog.getBirthDate()).isNull();
    }

    // ── Constructeurs ──────────────────────────────────────────────────────────

    @Test
    void noArgsConstructor_shouldCreateEmptyDog() {
        Dog dog = new Dog();

        assertThat(dog.getId()).isNull();
        assertThat(dog.getName()).isNull();
        assertThat(dog.getBreed()).isNull();
        assertThat(dog.getBirthDate()).isNull();
    }

    @Test
    void allArgsConstructor_shouldCreateDog_withAllFields() {
        UUID id = UUID.randomUUID();
        Date birthDate = new Date();

        Dog dog = new Dog(id, "Buddy", DogBreed.GOLDEN_RETRIEVER, birthDate);

        assertThat(dog.getId()).isEqualTo(id);
        assertThat(dog.getName()).isEqualTo("Buddy");
        assertThat(dog.getBreed()).isEqualTo(DogBreed.GOLDEN_RETRIEVER);
        assertThat(dog.getBirthDate()).isEqualTo(birthDate);
    }

    // ── Getters / Setters ──────────────────────────────────────────────────────

    @Test
    void setters_shouldUpdateFields() {
        Dog dog = new Dog();
        UUID id = UUID.randomUUID();
        Date birthDate = new Date();

        dog.setId(id);
        dog.setName("Max");
        dog.setBreed(DogBreed.BEAGLE);
        dog.setBirthDate(birthDate);

        assertThat(dog.getId()).isEqualTo(id);
        assertThat(dog.getName()).isEqualTo("Max");
        assertThat(dog.getBreed()).isEqualTo(DogBreed.BEAGLE);
        assertThat(dog.getBirthDate()).isEqualTo(birthDate);
    }

    // ── Enum DogBreed ──────────────────────────────────────────────────────────

    @Test
    void breed_shouldAcceptAllEnumValues() {
        for (DogBreed breed : DogBreed.values()) {
            Dog dog = Dog.builder().name("Test").breed(breed).build();
            assertThat(dog.getBreed()).isEqualTo(breed);
        }
    }
}