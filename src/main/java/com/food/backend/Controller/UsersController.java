package com.food.backend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.backend.DTO.UserDTO;
import com.food.backend.Service.UsersService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UsersController {
    @Autowired
    private UsersService userService;

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{phone}")
    public UserDTO getUserByPhone(@PathVariable Long phone) {
        return userService.getUserByPhone(phone);
    }

    @PostMapping("/add")
    public String addUser(@RequestBody UserDTO user) {
        userService.saveUser(user);
        return "Added";
    }
    
}
