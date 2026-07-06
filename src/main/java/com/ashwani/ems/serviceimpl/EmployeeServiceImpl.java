package com.ashwani.ems.serviceimpl;

import com.ashwani.ems.dto.EmployeeRequestDto;
import com.ashwani.ems.dto.EmployeeResponseDto;
import com.ashwani.ems.entity.Employee;
import com.ashwani.ems.exception.DuplicateEmailException;
import com.ashwani.ems.exception.ResourceNotFoundException;
import com.ashwani.ems.repository.EmployeeRepository;
import com.ashwani.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation — all business logic lives here.
 * Controller calls this; this calls the repository.
 * This is the Controller → Service → Repository layered architecture.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    // ──────────────────────────────────────────────
    // CREATE
    // ──────────────────────────────────────────────
    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        log.debug("Creating employee with email: {}", requestDto.getEmail());

        // Business rule: email must be unique
        if (employeeRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicateEmailException(
                    "Employee with email '" + requestDto.getEmail() + "' already exists.");
        }

        Employee employee = mapToEntity(requestDto);
        Employee saved = employeeRepository.save(employee);

        log.debug("Employee created successfully with ID: {}", saved.getId());
        return mapToResponseDto(saved);
    }

    // ──────────────────────────────────────────────
    // READ — Single
    // ──────────────────────────────────────────────
    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {
        Employee employee = findById(id);
        return mapToResponseDto(employee);
    }

    // ──────────────────────────────────────────────
    // READ — All (paginated)
    // ──────────────────────────────────────────────
    @Override
    public Page<EmployeeResponseDto> getAllEmployees(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("firstName").ascending());
        return employeeRepository.findAll(pageable).map(this::mapToResponseDto);
    }

    // ──────────────────────────────────────────────
    // UPDATE
    // ──────────────────────────────────────────────
    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto requestDto) {
        log.debug("Updating employee with ID: {}", id);

        Employee existing = findById(id);

        // Check if the new email conflicts with ANOTHER employee's email
        if (employeeRepository.existsByEmailAndIdNot(requestDto.getEmail(), id)) {
            throw new DuplicateEmailException(
                    "Email '" + requestDto.getEmail() + "' is already used by another employee.");
        }

        // Update fields
        existing.setFirstName(requestDto.getFirstName());
        existing.setLastName(requestDto.getLastName());
        existing.setEmail(requestDto.getEmail());
        existing.setPhone(requestDto.getPhone());
        existing.setDepartment(requestDto.getDepartment());
        existing.setDesignation(requestDto.getDesignation());
        existing.setSalary(requestDto.getSalary());

        Employee updated = employeeRepository.save(existing);
        log.debug("Employee updated successfully: {}", id);
        return mapToResponseDto(updated);
    }

    // ──────────────────────────────────────────────
    // DELETE
    // ──────────────────────────────────────────────
    @Override
    public void deleteEmployee(Long id) {
        log.debug("Deleting employee with ID: {}", id);
        Employee employee = findById(id); // throws 404 if not found
        employeeRepository.delete(employee);
        log.debug("Employee deleted: {}", id);
    }

    // ──────────────────────────────────────────────
    // SEARCH — By Department
    // ──────────────────────────────────────────────
    @Override
    public List<EmployeeResponseDto> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department)
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────
    // SEARCH — By Keyword (paginated)
    // ──────────────────────────────────────────────
    @Override
    public Page<EmployeeResponseDto> searchEmployees(String keyword, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("firstName").ascending());
        return employeeRepository.searchByKeyword(keyword, pageable).map(this::mapToResponseDto);
    }

    // ──────────────────────────────────────────────
    // Private helpers
    // ──────────────────────────────────────────────

    /** Fetch employee or throw 404 */
    private Employee findById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with ID: " + id));
    }

    /** DTO → Entity */
    private Employee mapToEntity(EmployeeRequestDto dto) {
        Employee e = new Employee();
        e.setFirstName(dto.getFirstName());
        e.setLastName(dto.getLastName());
        e.setEmail(dto.getEmail());
        e.setPhone(dto.getPhone());
        e.setDepartment(dto.getDepartment());
        e.setDesignation(dto.getDesignation());
        e.setSalary(dto.getSalary());
        return e;
    }

    /** Entity → Response DTO */
    private EmployeeResponseDto mapToResponseDto(Employee e) {
        return new EmployeeResponseDto(
                e.getId(),
                e.getFirstName(),
                e.getLastName(),
                e.getEmail(),
                e.getPhone(),
                e.getDepartment(),
                e.getDesignation(),
                e.getSalary()
        );
    }
}
