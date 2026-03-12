package com.example.demotddapi.services;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DogServiceImpl implements DogService {
    @Override
    public List<Dog> findAll() {
        return List.of();
    }

    @Override
    public Dog findById(UUID id) {
        return null;
    }

    @Override
    public List<Dog> findAllByBreed(DogBreed breed) {
        return List.of();
    }

    @Override
    public Dog create(Dog dog) {
        return null;
    }

    @Override
    public Dog update(UUID id, Dog dogInfos) {
        return null;
    }

    @Override
    public void delete(UUID id) {

    }
}
