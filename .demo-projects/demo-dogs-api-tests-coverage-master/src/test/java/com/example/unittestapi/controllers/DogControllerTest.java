package com.example.unittestapi.controllers;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import com.example.unittestapi.exceptions.DogNotFoundException;
import com.example.unittestapi.services.DogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DogController.class)
class DogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DogService dogService;

    // ── Fixtures ───────────────────────────────────────────────────────────────

    private Dog buildDog(UUID id, String name, DogBreed breed) {
        return Dog.builder()
                .id(id)
                .name(name)
                .breed(breed)
                .birthDate(new Date())
                .build();
    }

    // ── GET /api/dogs ──────────────────────────────────────────────────────────

    @Test
    void getAll_shouldReturn200_withListOfDogs() throws Exception {
        List<Dog> dogs = List.of(
                buildDog(UUID.randomUUID(), "Rex",    DogBreed.LABRADOR),
                buildDog(UUID.randomUUID(), "Snoopy", DogBreed.BEAGLE)
        );
        when(dogService.findAll()).thenReturn(dogs);

        mockMvc.perform(get("/api/dogs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Rex"))
                .andExpect(jsonPath("$[1].name").value("Snoopy"));
    }

    @Test
    void getAll_shouldReturn200_withEmptyList_whenNoDogs() throws Exception {
        when(dogService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/dogs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // ── GET /api/dogs/{id} ─────────────────────────────────────────────────────

    @Test
    void getById_shouldReturn200_withDog_whenExists() throws Exception {
        UUID id  = UUID.randomUUID();
        Dog dog  = buildDog(id, "Rex", DogBreed.LABRADOR);
        when(dogService.findById(id)).thenReturn(dog);

        mockMvc.perform(get("/api/dogs/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rex"))
                .andExpect(jsonPath("$.breed").value("LABRADOR"));
    }

    @Test
    void getById_shouldReturn404_whenNotExists() throws Exception {
        UUID id = UUID.randomUUID();
        when(dogService.findById(id)).thenThrow(new DogNotFoundException(id));

        mockMvc.perform(get("/api/dogs/{id}", id))
                .andExpect(status().isNotFound());
    }

    // ── GET /api/dogs/breed/{breed} ────────────────────────────────────────────

    @Test
    void getByBreed_shouldReturn200_withMatchingDogs() throws Exception {
        List<Dog> labradors = List.of(
                buildDog(UUID.randomUUID(), "Rex", DogBreed.LABRADOR),
                buildDog(UUID.randomUUID(), "Max", DogBreed.LABRADOR)
        );
        when(dogService.findByBreed(DogBreed.LABRADOR)).thenReturn(labradors);

        mockMvc.perform(get("/api/dogs/breed/{breed}", "LABRADOR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].breed").value("LABRADOR"))
                .andExpect(jsonPath("$[1].breed").value("LABRADOR"));
    }

    @Test
    void getByBreed_shouldReturn200_withEmptyList_whenNoMatch() throws Exception {
        when(dogService.findByBreed(DogBreed.POODLE)).thenReturn(List.of());

        mockMvc.perform(get("/api/dogs/breed/{breed}", "POODLE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void getByBreed_shouldReturn400_withInvalidBreed() throws Exception {
        mockMvc.perform(get("/api/dogs/breed/{breed}", "INVALID_BREED"))
                .andExpect(status().isBadRequest());
    }

    // ── POST /api/dogs ─────────────────────────────────────────────────────────

    @Test
    void create_shouldReturn201_withCreatedDog() throws Exception {
        Dog input  = buildDog(null, "Bella", DogBreed.GOLDEN_RETRIEVER);
        Dog saved  = buildDog(UUID.randomUUID(), "Bella", DogBreed.GOLDEN_RETRIEVER);
        when(dogService.create(any(Dog.class))).thenReturn(saved);

        mockMvc.perform(post("/api/dogs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.name").value("Bella"))
                .andExpect(jsonPath("$.breed").value("GOLDEN_RETRIEVER"));

        verify(dogService).create(any(Dog.class));
    }

    // ── PUT /api/dogs/{id} ─────────────────────────────────────────────────────

    @Test
    void update_shouldReturn200_withUpdatedDog_whenExists() throws Exception {
        UUID id      = UUID.randomUUID();
        Dog updates  = buildDog(null, "Rex Updated", DogBreed.BEAGLE);
        Dog updated  = buildDog(id,   "Rex Updated", DogBreed.BEAGLE);
        when(dogService.update(eq(id), any(Dog.class))).thenReturn(updated);

        mockMvc.perform(put("/api/dogs/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updates)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rex Updated"))
                .andExpect(jsonPath("$.breed").value("BEAGLE"));
    }

    @Test
    void update_shouldReturn404_whenNotExists() throws Exception {
        UUID id     = UUID.randomUUID();
        Dog updates = buildDog(null, "Rex Updated", DogBreed.BEAGLE);
        when(dogService.update(eq(id), any(Dog.class)))
                .thenThrow(new DogNotFoundException(id));

        mockMvc.perform(put("/api/dogs/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updates)))
                .andExpect(status().isNotFound());
    }

    // ── DELETE /api/dogs/{id} ──────────────────────────────────────────────────

    @Test
    void delete_shouldReturn204_whenExists() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(dogService).delete(id);

        mockMvc.perform(delete("/api/dogs/{id}", id))
                .andExpect(status().isNoContent());

        verify(dogService).delete(id);
    }

    @Test
    void delete_shouldReturn404_whenNotExists() throws Exception {
        UUID id = UUID.randomUUID();
        doThrow(new DogNotFoundException(id)).when(dogService).delete(id);

        mockMvc.perform(delete("/api/dogs/{id}", id))
                .andExpect(status().isNotFound());

        verify(dogService).delete(id);
    }
}