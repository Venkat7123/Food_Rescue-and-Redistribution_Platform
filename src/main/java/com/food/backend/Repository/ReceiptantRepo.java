package com.food.backend.Repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.backend.Entity.Receiptent;

public interface ReceiptantRepo extends JpaRepository<Receiptent, UUID>{
    Optional<Receiptent> findByPhone(Long phone);
}
