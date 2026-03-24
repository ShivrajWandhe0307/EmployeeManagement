package com.example.EmployeeManagementWithRole.DTO;


import com.example.EmployeeManagementWithRole.Entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class EmployeeDTO {

    private Long id;
    private String name;
    private String email;
    private String salary;


    public static EmployeeDTO fromEntity(Employee employee)
    {
        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .salary(employee.getSalary())
                .email(employee.getEmail())
                .build();
    }
}
