package com.example.unittestapi.repositories;

import com.example.unittestapi.entities.Dog;
import com.example.unittestapi.entities.DogBreed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DogRepository extends JpaRepository<Dog, UUID> {
    List<Dog> getDogsByBreed(DogBreed breed);
}
