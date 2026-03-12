package com.example.unittestapi.services;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import com.example.unittestapi.exceptions.DogNotFoundException;
import com.example.unittestapi.repositories.DogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @Mock
    private DogRepository dogRepository;

    @InjectMocks
    private DogServiceImpl dogService;

    // ── Fixtures ───────────────────────────────────────────────────────────────

    private Dog buildDog(String name, DogBreed breed) {
        return Dog.builder()
                .id(UUID.randomUUID())
                .name(name)
                .breed(breed)
                .birthDate(new Date())
                .build();
    }

    // ── findAll ────────────────────────────────────────────────────────────────

    @Test
    void findAll_shouldReturnAllDogs() {
        List<Dog> dogs = List.of(
                buildDog("Rex", DogBreed.LABRADOR),
                buildDog("Snoopy", DogBreed.BEAGLE)
        );
        when(dogRepository.findAll()).thenReturn(dogs);

        List<Dog> result = dogService.findAll();

        assertThat(result).hasSize(2);
        verify(dogRepository).findAll();
    }

    @Test
    void findAll_shouldReturnEmptyList_whenNoDogs() {
        when(dogRepository.findAll()).thenReturn(List.of());

        List<Dog> result = dogService.findAll();

        assertThat(result).isEmpty();
    }

    // ── findById ───────────────────────────────────────────────────────────────

    @Test
    void findById_shouldReturnDog_whenExists() {
        Dog dog = buildDog("Rex", DogBreed.LABRADOR);
        when(dogRepository.findById(dog.getId())).thenReturn(Optional.of(dog));

        Dog result = dogService.findById(dog.getId());

        assertThat(result.getName()).isEqualTo("Rex");
        assertThat(result.getBreed()).isEqualTo(DogBreed.LABRADOR);
    }

    @Test
    void findById_shouldThrowDogNotFoundException_whenNotExists() {
        UUID id = UUID.randomUUID();
        when(dogRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> dogService.findById(id))
                .isInstanceOf(DogNotFoundException.class)
                .hasMessageContaining(id.toString());
    }

    // ── findByBreed ────────────────────────────────────────────────────────────

    @Test
    void findByBreed_shouldReturnMatchingDogs() {
        List<Dog> labradors = List.of(
                buildDog("Rex", DogBreed.LABRADOR),
                buildDog("Max", DogBreed.LABRADOR)
        );
        when(dogRepository.getDogsByBreed(DogBreed.LABRADOR)).thenReturn(labradors);

        List<Dog> result = dogService.findByBreed(DogBreed.LABRADOR);

        assertThat(result).hasSize(2);
        assertThat(result).allMatch(d -> d.getBreed() == DogBreed.LABRADOR);
    }

    @Test
    void findByBreed_shouldReturnEmpty_whenNoMatch() {
        when(dogRepository.getDogsByBreed(DogBreed.POODLE)).thenReturn(List.of());

        List<Dog> result = dogService.findByBreed(DogBreed.POODLE);

        assertThat(result).isEmpty();
    }

    // ── create ─────────────────────────────────────────────────────────────────

    @Test
    void create_shouldSaveAndReturnDog() {
        Dog dog = buildDog("Bella", DogBreed.GOLDEN_RETRIEVER);
        when(dogRepository.save(dog)).thenReturn(dog);

        Dog result = dogService.create(dog);

        assertThat(result.getName()).isEqualTo("Bella");
        verify(dogRepository).save(dog);
    }

    // ── update ─────────────────────────────────────────────────────────────────

    @Test
    void update_shouldModifyAndSaveDog_whenExists() {
        Dog existing = buildDog("Rex", DogBreed.LABRADOR);
        Dog updates  = buildDog("Rex Updated", DogBreed.BEAGLE);

        when(dogRepository.findById(existing.getId())).thenReturn(Optional.of(existing));
        when(dogRepository.save(any(Dog.class))).thenAnswer(inv -> inv.getArgument(0));

        Dog result = dogService.update(existing.getId(), updates);

        assertThat(result.getName()).isEqualTo("Rex Updated");
        assertThat(result.getBreed()).isEqualTo(DogBreed.BEAGLE);
        verify(dogRepository).save(existing);
    }

    @Test
    void update_shouldThrowDogNotFoundException_whenNotExists() {
        UUID id = UUID.randomUUID();
        Dog updates = buildDog("New Name", DogBreed.BEAGLE);
        when(dogRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> dogService.update(id, updates))
                .isInstanceOf(DogNotFoundException.class);

        verify(dogRepository, never()).save(any());
    }

    // ── delete ─────────────────────────────────────────────────────────────────

    @Test
    void delete_shouldCallDeleteById_whenExists() {
        UUID id = UUID.randomUUID();
        when(dogRepository.existsById(id)).thenReturn(true);

        dogService.delete(id);

        verify(dogRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrowDogNotFoundException_whenNotExists() {
        UUID id = UUID.randomUUID();
        when(dogRepository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> dogService.delete(id))
                .isInstanceOf(DogNotFoundException.class);

        verify(dogRepository, never()).deleteById(any());
    }
}