package com.ashwani.ems.controller;

import com.ashwani.ems.dto.EmployeeRequestDto;
import com.ashwani.ems.dto.EmployeeResponseDto;
import com.ashwani.ems.response.ApiResponse;
import com.ashwani.ems.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller — handles all HTTP requests for /api/v1/employees.
 *
 * Endpoints:
 *  POST    /api/v1/employees                    → Create employee
 *  GET     /api/v1/employees/{id}               → Get by ID
 *  GET     /api/v1/employees                    → Get all (paginated)
 *  PUT     /api/v1/employees/{id}               → Update employee
 *  DELETE  /api/v1/employees/{id}               → Delete employee
 *  GET     /api/v1/employees/department/{name}  → Get by department
 *  GET     /api/v1/employees/search?q=keyword   → Search by name/email
 */
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // ──────────────────────────────────────────────
    // POST /api/v1/employees
    // Create a new employee
    // ──────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> createEmployee(
            @Valid @RequestBody EmployeeRequestDto requestDto) {

        EmployeeResponseDto created = employeeService.createEmployee(requestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Employee created successfully", created));
    }

    // ──────────────────────────────────────────────
    // GET /api/v1/employees/{id}
    // Get a single employee by ID
    // ──────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponseDto employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(ApiResponse.success("Employee fetched successfully", employee));
    }

    // ──────────────────────────────────────────────
    // GET /api/v1/employees?page=0&size=10
    // Get all employees with pagination
    // ──────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<ApiResponse<Page<EmployeeResponseDto>>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EmployeeResponseDto> employees = employeeService.getAllEmployees(page, size);
        return ResponseEntity.ok(ApiResponse.success("Employees fetched successfully", employees));
    }

    // ──────────────────────────────────────────────
    // PUT /api/v1/employees/{id}
    // Update employee details
    // ──────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDto requestDto) {

        EmployeeResponseDto updated = employeeService.updateEmployee(id, requestDto);
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", updated));
    }

    // ──────────────────────────────────────────────
    // DELETE /api/v1/employees/{id}
    // Delete an employee
    // ──────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully", null));
    }

    // ──────────────────────────────────────────────
    // GET /api/v1/employees/department/{department}
    // Get all employees in a department
    // ──────────────────────────────────────────────
    @GetMapping("/department/{department}")
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getByDepartment(
            @PathVariable String department) {

        List<EmployeeResponseDto> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(ApiResponse.success(
                "Employees in department '" + department + "'", employees));
    }

    // ──────────────────────────────────────────────
    // GET /api/v1/employees/search?q=john&page=0&size=5
    // Search employees by name or email
    // ──────────────────────────────────────────────
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<EmployeeResponseDto>>> searchEmployees(
            @RequestParam("q") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<EmployeeResponseDto> results = employeeService.searchEmployees(keyword, page, size);
        return ResponseEntity.ok(ApiResponse.success(
                "Search results for '" + keyword + "'", results));
    }
}
