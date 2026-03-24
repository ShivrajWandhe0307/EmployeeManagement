package com.example.EmployeeManagementWithRole.Repository;

import com.example.EmployeeManagementWithRole.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
