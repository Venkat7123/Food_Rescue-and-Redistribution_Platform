package com.food.backend.Repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.backend.Entity.Users;

public interface UserRepo extends JpaRepository<Users, UUID>{
    Optional<Users> findByPhone(Long phone);
}
