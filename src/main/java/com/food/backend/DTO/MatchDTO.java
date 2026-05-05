package com.food.backend.DTO;

import java.util.List;

import com.food.backend.Entity.Food;
import com.food.backend.Entity.Org;
import com.food.backend.Entity.Receiptent;
import com.food.backend.Entity.Users;

import lombok.Data;

@Data
public class MatchDTO {

    private List<Food> foodItems;

    private List<Org> orgs;

    private List<Users> users;

    private List<Receiptent> receiptents;
}
