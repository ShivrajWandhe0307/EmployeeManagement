package com.example.EmployeeManagementWithRole.Exception;

public class UserNameAndPasswordInvalid extends RuntimeException {
    public UserNameAndPasswordInvalid(String message)
    {
        super(message);
    }
}
