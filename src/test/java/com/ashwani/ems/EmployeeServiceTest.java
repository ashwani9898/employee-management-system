package com.ashwani.ems;

import com.ashwani.ems.dto.EmployeeRequestDto;
import com.ashwani.ems.dto.EmployeeResponseDto;
import com.ashwani.ems.entity.Employee;
import com.ashwani.ems.exception.DuplicateEmailException;
import com.ashwani.ems.exception.ResourceNotFoundException;
import com.ashwani.ems.repository.EmployeeRepository;
import com.ashwani.ems.serviceimpl.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private EmployeeRequestDto requestDto;
    private Employee savedEmployee;

    @BeforeEach
    void setUp() {
        requestDto = new EmployeeRequestDto(
                "Ashwani", "Kumar", "ashwani@test.com",
                "9717463764", "Engineering", "Java Developer", 50000.0);

        savedEmployee = new Employee(
                1L, "Ashwani", "Kumar", "ashwani@test.com",
                "9717463764", "Engineering", "Java Developer", 50000.0);
    }

    @Test
    @DisplayName("Should create employee when email is unique")
    void createEmployee_success() {
        when(employeeRepository.existsByEmail(anyString())).thenReturn(false);
        when(employeeRepository.save(any(Employee.class))).thenReturn(savedEmployee);

        EmployeeResponseDto result = employeeService.createEmployee(requestDto);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("ashwani@test.com");
        assertThat(result.getFirstName()).isEqualTo("Ashwani");
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Should throw DuplicateEmailException when email already exists")
    void createEmployee_duplicateEmail_throwsException() {
        when(employeeRepository.existsByEmail(anyString())).thenReturn(true);

        assertThatThrownBy(() -> employeeService.createEmployee(requestDto))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessageContaining("already exists");

        verify(employeeRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should return employee when found by ID")
    void getEmployeeById_success() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(savedEmployee));

        EmployeeResponseDto result = employeeService.getEmployeeById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getDepartment()).isEqualTo("Engineering");
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when employee ID not found")
    void getEmployeeById_notFound_throwsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> employeeService.getEmployeeById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Should delete employee when found")
    void deleteEmployee_success() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(savedEmployee));
        doNothing().when(employeeRepository).delete(any(Employee.class));

        assertThatCode(() -> employeeService.deleteEmployee(1L))
                .doesNotThrowAnyException();

        verify(employeeRepository, times(1)).delete(savedEmployee);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException on delete if ID not found")
    void deleteEmployee_notFound_throwsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> employeeService.deleteEmployee(99L))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(employeeRepository, never()).delete(any());
    }
}
