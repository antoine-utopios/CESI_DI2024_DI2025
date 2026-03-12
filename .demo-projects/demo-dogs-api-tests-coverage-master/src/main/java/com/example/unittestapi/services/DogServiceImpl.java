package com.example.unittestapi.services;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import com.example.unittestapi.exceptions.DogNotFoundException;
import com.example.unittestapi.repositories.DogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DogServiceImpl implements DogService {

    private final DogRepository dogRepository;

    @Override
    public List<Dog> findAll() {
        return dogRepository.findAll();
    }

    @Override
    public Dog findById(UUID id) {
        return dogRepository.findById(id)
                .orElseThrow(() -> new DogNotFoundException(id));
    }

    @Override
    public List<Dog> findByBreed(DogBreed breed) {
        return dogRepository.getDogsByBreed(breed);
    }

    @Override
    public Dog create(Dog dog) {
        return dogRepository.save(dog);
    }

    @Override
    public Dog update(UUID id, Dog dog) {
        Dog existing = findById(id);
        existing.setName(dog.getName());
        existing.setBreed(dog.getBreed());
        existing.setBirthDate(dog.getBirthDate());
        return dogRepository.save(existing);
    }

    @Override
    public void delete(UUID id) {
        if (!dogRepository.existsById(id)) {
            throw new DogNotFoundException(id);
        }
        dogRepository.deleteById(id);
    }
}