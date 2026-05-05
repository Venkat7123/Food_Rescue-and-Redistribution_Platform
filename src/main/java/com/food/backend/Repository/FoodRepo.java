package com.food.backend.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.food.backend.Entity.Food;

@Repository
public interface FoodRepo extends JpaRepository<Food, UUID> {
    Optional<Food> findByName(String name);
}
