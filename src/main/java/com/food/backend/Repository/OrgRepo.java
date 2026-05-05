package com.food.backend.Repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.backend.Entity.Org;

public interface OrgRepo extends JpaRepository<Org, UUID>{
    Optional<Org> findByPhone(Long phone);
}
