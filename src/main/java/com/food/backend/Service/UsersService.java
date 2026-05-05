package com.food.backend.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.backend.DTO.UserDTO;
import com.food.backend.Entity.Users;
import com.food.backend.Repository.UserRepo;

@Service
public class UsersService {
    
    @Autowired
    private UserRepo userRepo;

    public void saveUser(UserDTO user) {
        Users entity = new Users();
        entity.setName(user.getName());
        entity.setPhone(user.getPhone());
        entity.setRole(user.getRole());
        
        userRepo.save(entity);
    }

    public List<UserDTO> getAllUsers() {
        List<Users> users = userRepo.findAll();

        List<UserDTO> userDTOs = users.stream().map(user -> {
            UserDTO dto = new UserDTO();
            dto.setName(user.getName());
            dto.setPhone(user.getPhone());
            dto.setRole(user.getRole());
            return dto;
        }).toList();

        return userDTOs;
    }

    public UserDTO getUserByPhone(Long phone) {
        Users user = userRepo.findByPhone(phone).orElse(null);

        if (user == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        return dto;
    }

    public List<Users> getAllUsersforMatch() {
        return userRepo.findAll();
    }

    
}
