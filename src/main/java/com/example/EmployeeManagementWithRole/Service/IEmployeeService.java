package com.example.EmployeeManagementWithRole.Service;

import com.example.EmployeeManagementWithRole.DTO.EmployeeDTO;
import com.example.EmployeeManagementWithRole.Entity.Employee;
import com.example.EmployeeManagementWithRole.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IEmployeeService implements EmployeeService {


    private final EmployeeRepository employeeRepository;
    @Override
    public EmployeeDTO registerEmployee(EmployeeDTO employeeDTO) {
        Employee employee=Employee.builder()
                .name(employeeDTO.getName())
                .email(employeeDTO.getEmail())
                .salary(employeeDTO.getSalary())
                .build();
        employee=employeeRepository.save(employee);
        return EmployeeDTO.fromEntity(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> all=employeeRepository.findAll();
        return all.stream().map(EmployeeDTO::fromEntity).collect(Collectors.toList());
    }

    @Override
    public Optional<EmployeeDTO> getEmployee(Long id) {
        Optional<Employee> getEmployee=employeeRepository.findById(id);
        return getEmployee.map(EmployeeDTO::fromEntity);
    }

    @Override
    public Boolean deleteEmployee(Long id) {
        if(employeeRepository.existsById(id))
        {
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        return null;
    }
}
