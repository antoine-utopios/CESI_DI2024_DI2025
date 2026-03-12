package com.example.demotddapi.repositories;

import com.example.demotddapi.entities.Dog;
import com.example.demotddapi.entities.DogBreed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DogRepository extends JpaRepository<Dog, UUID> {
    List<Dog> getDogByBreed(DogBreed breed);
}
