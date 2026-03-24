package com.example.EmployeeManagementWithRole.Service;


import com.example.EmployeeManagementWithRole.DTO.EmployeeDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface EmployeeService {


    public EmployeeDTO registerEmployee(EmployeeDTO employeeDTO);

    public List<EmployeeDTO> getAllEmployees();

    public Optional<EmployeeDTO> getEmployee(Long id);

    public Boolean deleteEmployee(Long id);


    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);
}
