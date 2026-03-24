package com.example.EmployeeManagementWithRole.Controller;


import com.example.EmployeeManagementWithRole.DTO.EmployeeDTO;
import com.example.EmployeeManagementWithRole.Exception.EmployeeNotFound;
import com.example.EmployeeManagementWithRole.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    @PostMapping()
    public ResponseEntity<EmployeeDTO> newEmployee(@RequestBody EmployeeDTO employeeDTO)
    {
        EmployeeDTO employeeDTO1=employeeService.registerEmployee(employeeDTO);
        return new ResponseEntity<>(employeeDTO1, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeDTO>> allEmployee()
    {
        List<EmployeeDTO> all=employeeService.getAllEmployees();
        if(all.isEmpty())
        {
            throw new RuntimeException("Employee Data Not Found");
        }
        return ResponseEntity.ok(all);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Long id)
    {
        EmployeeDTO employeeDTO=employeeService.getEmployee(id).orElseThrow(()->new EmployeeNotFound("Employee Not Found"));
        return ResponseEntity.ok(employeeDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id)
    {
        Boolean status=employeeService.deleteEmployee(id);
        if(status)
        {
            return ResponseEntity.ok("Employee Deleted");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not Fond With Id:"+id);
    }
}
