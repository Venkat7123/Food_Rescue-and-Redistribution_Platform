package com.food.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.backend.DTO.ReceiptantDTO;
import com.food.backend.Service.ReceiptantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/receiptants")
public class ReceiptantController {
    @Autowired
    private ReceiptantService receiptantService;

    @GetMapping
    public List<ReceiptantDTO> getAllUsers() {
        return receiptantService.getAllUsers();
    }

    @GetMapping("/{phone}")
    public ReceiptantDTO getUserByPhone(@PathVariable Long phone) {
        return receiptantService.getUserByPhone(phone);
    }

    @PostMapping("/add")
    public String addUser(@RequestBody ReceiptantDTO user) {
        receiptantService.saveUser(user);
        return "Added";
    }
    
}
