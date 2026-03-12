package com.example.unittestapi.services;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;

import java.util.List;
import java.util.UUID;

public interface DogService {
    List<Dog> findAll();
    Dog findById(UUID id);
    List<Dog> findByBreed(DogBreed breed);
    Dog create(Dog dog);
    Dog update(UUID id, Dog dog);
    void delete(UUID id);
}