package com.food.backend.DTO;

import com.food.backend.Common.Role;

import lombok.Data;

@Data
public class UserDTO {
    private String name;

    private Role role;

    private Long phone;
}
