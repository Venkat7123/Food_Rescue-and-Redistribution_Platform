package com.food.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.food.backend.Entity.Receiptent;
import com.food.backend.DTO.ReceiptantDTO;
import com.food.backend.Repository.ReceiptantRepo;

@Service
public class ReceiptantService {
    
    @Autowired
    private ReceiptantRepo receiptantRepo;

    public void saveUser(ReceiptantDTO user) {
        Receiptent entity = new Receiptent();
        entity.setName(user.getName());
        entity.setPhone(user.getPhone());
        
        receiptantRepo.save(entity);
    }

    public List<ReceiptantDTO> getAllUsers() {
        List<Receiptent> users = receiptantRepo.findAll();

        List<ReceiptantDTO> userDTOs = users.stream().map(user -> {
            ReceiptantDTO dto = new ReceiptantDTO();
            dto.setName(user.getName());
            dto.setPhone(user.getPhone());
            return dto;
        }).toList();

        return userDTOs;
    }

    public ReceiptantDTO getUserByPhone(Long phone) {
        Receiptent user = receiptantRepo.findByPhone(phone).orElse(null);

        if (user == null) {
            return null;
        }

        ReceiptantDTO dto = new ReceiptantDTO();
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        return dto;
    }

    public Receiptent getReceiptantsforMatch(Long phone) {
        return receiptantRepo.findByPhone(phone).orElse(null);
    }

}
