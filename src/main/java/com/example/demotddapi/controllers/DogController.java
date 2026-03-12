package com.example.demotddapi.controllers;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import com.example.demotddapi.services.DogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("api/dogs")
@RestController
@RequiredArgsConstructor
public class DogController {
    private final DogService dogService;

    @GetMapping
    public List<Dog> getAllDogs() {
        return dogService.findAll();
    }

    @GetMapping("{dogId}")
    public Dog getDogById(@PathVariable UUID dogId) {
        return dogService.findById(dogId);
    }

    @GetMapping("breed/{breed}")
    public List<Dog> getAllDogsByBreed(@PathVariable DogBreed breed) {
        return dogService.findAllByBreed(breed);
    }

    @PostMapping
    public Dog addNewDog(@RequestBody Dog newDog) {
        return dogService.create(newDog);
    }

    @PutMapping("{dogId}")
    public Dog editDogById(@PathVariable UUID dogId, @RequestBody Dog newInfos) {
        return dogService.update(dogId, newInfos);
    }

    @DeleteMapping("{dogId}")
    public void deleteDogById(@PathVariable UUID dogId) {
        dogService.delete(dogId);
    }
}
