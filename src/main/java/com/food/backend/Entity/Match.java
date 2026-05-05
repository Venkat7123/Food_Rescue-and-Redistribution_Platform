package com.food.backend.Entity;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "matching")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToMany(mappedBy = "matching")
    private List<Food> foodItems;

    @OneToMany(mappedBy = "matching")
    private List<Org> orgs;

    @OneToMany(mappedBy = "matching")
    private List<Users> users;

    @OneToMany(mappedBy = "match")
    private List<Receiptent> receiptents;
}
