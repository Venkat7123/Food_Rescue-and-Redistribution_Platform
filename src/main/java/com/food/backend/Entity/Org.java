package com.food.backend.Entity;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "organization")
public class Org {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String headName;

    private Long phone;

    private String address;

    @ManyToOne
    @JoinColumn(name = "matching_id")
    private Match matching;

    @OneToMany(mappedBy="organization")
    private List<Users> users;
}
