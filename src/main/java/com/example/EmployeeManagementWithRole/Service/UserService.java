package com.example.EmployeeManagementWithRole.Service;


import com.example.EmployeeManagementWithRole.Configuration.AuthResponse;
import com.example.EmployeeManagementWithRole.DTO.UserDTO;

public interface UserService
{
    public UserDTO newUser(UserDTO userDTO);

    public AuthResponse loginUser(String userName, String password);
}