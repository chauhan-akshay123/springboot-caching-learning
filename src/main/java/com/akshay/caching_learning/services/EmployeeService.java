package com.akshay.caching_learning.services;

import com.akshay.caching_learning.dto.EmployeeDto;

public interface EmployeeService {
    void deleteEmployee(Long id);

    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    EmployeeDto createNewEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long id);
}
