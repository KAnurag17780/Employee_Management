package net.anurag.ems_backend.service;

import net.anurag.ems_backend.dto.EmployeeDto;

import java.util.List;

// here I Define abstract functions for the business  logic
public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployees();

    EmployeeDto updateEmployee(Long employeeId , EmployeeDto updatedEmployee);

    public void deleteEmployee(Long employeeId);
}
