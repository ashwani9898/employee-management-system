package com.ashwani.ems.service;

import com.ashwani.ems.dto.EmployeeRequestDto;
import com.ashwani.ems.dto.EmployeeResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Service interface — defines the business operations for employees.
 * The controller depends on this interface, not the implementation.
 * This is good OOP practice (programming to an interface).
 */
public interface EmployeeService {

    /** Create a new employee */
    EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto);

    /** Get employee by ID */
    EmployeeResponseDto getEmployeeById(Long id);

    /** Get all employees (paginated) */
    Page<EmployeeResponseDto> getAllEmployees(int page, int size);

    /** Update an existing employee */
    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto requestDto);

    /** Delete employee by ID */
    void deleteEmployee(Long id);

    /** Get all employees in a department */
    List<EmployeeResponseDto> getEmployeesByDepartment(String department);

    /** Search employees by name or email */
    Page<EmployeeResponseDto> searchEmployees(String keyword, int page, int size);
}
