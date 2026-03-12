package com.example.demotddapi.services;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;

import java.util.List;
import java.util.UUID;

public interface DogService {
    List<Dog> findAll();
    Dog findById(UUID id);
    List<Dog> findAllByBreed(DogBreed breed);

    Dog create(Dog dog);
    Dog update(UUID id, Dog dogInfos);
    void delete(UUID id);
}
