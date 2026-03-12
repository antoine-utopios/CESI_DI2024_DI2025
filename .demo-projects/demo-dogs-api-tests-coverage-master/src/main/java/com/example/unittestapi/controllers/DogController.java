package com.example.unittestapi.controllers;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import com.example.unittestapi.services.DogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/dogs")
@RequiredArgsConstructor
public class DogController {

    private final DogService dogService;

    @GetMapping
    public List<Dog> getAll() {
        return dogService.findAll();
    }

    @GetMapping("/{id}")
    public Dog getById(@PathVariable UUID id) {
        return dogService.findById(id);
    }

    @GetMapping("/breed/{breed}")
    public List<Dog> getByBreed(@PathVariable DogBreed breed) {
        return dogService.findByBreed(breed);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dog create(@RequestBody Dog dog) {
        return dogService.create(dog);
    }

    @PutMapping("/{id}")
    public Dog update(@PathVariable UUID id, @RequestBody Dog dog) {
        return dogService.update(id, dog);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        dogService.delete(id);
    }
}