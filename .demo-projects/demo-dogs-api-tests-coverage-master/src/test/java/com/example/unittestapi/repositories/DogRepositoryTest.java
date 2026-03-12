package com.example.unittestapi.repositories;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class DogRepositoryTest {

    @Autowired
    private DogRepository dogRepository;

    private Dog labrador;
    private Dog beagle;
    private Dog golden;

    @BeforeEach
    void setUp() {
        dogRepository.deleteAll();

        labrador = dogRepository.save(Dog.builder()
                .name("Rex")
                .breed(DogBreed.LABRADOR)
                .birthDate(new Date())
                .build());

        beagle = dogRepository.save(Dog.builder()
                .name("Snoopy")
                .breed(DogBreed.BEAGLE)
                .birthDate(new Date())
                .build());

        golden = dogRepository.save(Dog.builder()
                .name("Buddy")
                .breed(DogBreed.GOLDEN_RETRIEVER)
                .birthDate(new Date())
                .build());
    }

    // ── findAll ────────────────────────────────────────────────────────────────

    @Test
    void findAll_shouldReturnAllDogs() {
        List<Dog> dogs = dogRepository.findAll();

        assertThat(dogs).hasSize(3);
    }

    // ── findById ───────────────────────────────────────────────────────────────

    @Test
    void findById_shouldReturnDog_whenExists() {
        Optional<Dog> result = dogRepository.findById(labrador.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Rex");
    }

    @Test
    void findById_shouldReturnEmpty_whenNotExists() {
        Optional<Dog> result = dogRepository.findById(UUID.randomUUID());

        assertThat(result).isEmpty();
    }

    // ── save ───────────────────────────────────────────────────────────────────

    @Test
    void save_shouldPersistDog_withGeneratedId() {
        Dog newDog = Dog.builder()
                .name("Bella")
                .breed(DogBreed.LABRADOR)
                .build();

        Dog saved = dogRepository.save(newDog);

        assertThat(saved.getId()).isNotNull();
        assertThat(dogRepository.findAll()).hasSize(4);
    }

    @Test
    void save_shouldUpdateDog_whenAlreadyExists() {
        labrador.setName("Rex Updated");
        Dog updated = dogRepository.save(labrador);

        assertThat(updated.getName()).isEqualTo("Rex Updated");
        assertThat(dogRepository.findAll()).hasSize(3); // pas de doublon
    }

    // ── deleteById ─────────────────────────────────────────────────────────────

    @Test
    void deleteById_shouldRemoveDog() {
        dogRepository.deleteById(labrador.getId());

        assertThat(dogRepository.findById(labrador.getId())).isEmpty();
        assertThat(dogRepository.findAll()).hasSize(2);
    }

    // ── getDogsByBreed ─────────────────────────────────────────────────────────

    @Test
    void getDogsByBreed_shouldReturnMatchingDogs() {
        List<Dog> labradors = dogRepository.getDogsByBreed(DogBreed.LABRADOR);

        assertThat(labradors).hasSize(1);
        assertThat(labradors.get(0).getName()).isEqualTo("Rex");
    }

    @Test
    void getDogsByBreed_shouldReturnEmpty_whenNoneMatch() {
        List<Dog> result = dogRepository.getDogsByBreed(DogBreed.POODLE);

        assertThat(result).isEmpty();
    }

    @Test
    void getDogsByBreed_shouldReturnMultipleDogs_whenSameBreed() {
        dogRepository.save(Dog.builder()
                .name("Rex 2")
                .breed(DogBreed.LABRADOR)
                .build());

        List<Dog> labradors = dogRepository.getDogsByBreed(DogBreed.LABRADOR);

        assertThat(labradors).hasSize(2);
        assertThat(labradors).extracting(Dog::getName)
                .containsExactlyInAnyOrder("Rex", "Rex 2");
    }

    // ── existsById ─────────────────────────────────────────────────────────────

    @Test
    void existsById_shouldReturnTrue_whenDogExists() {
        assertThat(dogRepository.existsById(labrador.getId())).isTrue();
    }

    @Test
    void existsById_shouldReturnFalse_whenDogNotExists() {
        assertThat(dogRepository.existsById(UUID.randomUUID())).isFalse();
    }
}