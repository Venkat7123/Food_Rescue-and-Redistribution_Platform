package com.food.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.backend.DTO.FoodDTO;
import com.food.backend.Service.FoodService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/food")
public class FoodController {
    @Autowired
    private FoodService foodService;

    @GetMapping
    public List<FoodDTO> getAllFood() {
        return foodService.getAllFood();
    }

    @GetMapping("/{name}")
    public FoodDTO getFoodByName(@PathVariable String name) {
        return foodService.getFoodByName(name);
    }

    @PostMapping("/add")
    public String addFood(@RequestBody FoodDTO food) {
        foodService.saveFood(food);
        return "Added";
    }
    
}
