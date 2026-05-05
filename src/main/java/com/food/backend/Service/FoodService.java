package com.food.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.backend.DTO.FoodDTO;
import com.food.backend.Entity.Food;
import com.food.backend.Repository.FoodRepo;

@Service
public class FoodService {

    @Autowired
    private FoodRepo foodRepo;

    public void saveFood(FoodDTO food) {
        Food entity = new Food();
        entity.setName(food.getName());
        entity.setQuantity(food.getQuantity());
        
        foodRepo.save(entity);
    }

    public List<FoodDTO> getAllFood() {
        List<Food> foods = foodRepo.findAll();

        List<FoodDTO> foodDTOs = foods.stream().map(food -> {
            FoodDTO dto = new FoodDTO();
            dto.setName(food.getName());
            dto.setQuantity(food.getQuantity());
            return dto;
        }).toList();

        return foodDTOs;
    }

    public FoodDTO getFoodByName(String name) {
        Food food = foodRepo.findByName(name).orElse(null);

        if (food == null) {
            return null;
        }

        FoodDTO dto = new FoodDTO();
        dto.setName(food.getName());
        dto.setQuantity(food.getQuantity());
        return dto;
    }
}
