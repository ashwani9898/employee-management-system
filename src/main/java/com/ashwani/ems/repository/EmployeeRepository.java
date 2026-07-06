package com.ashwani.ems.repository;

import com.ashwani.ems.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository layer — Spring Data JPA handles all SQL automatically.
 * We only define method signatures and Spring generates the queries.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /** Check if email already exists (used to prevent duplicates) */
    boolean existsByEmail(String email);

    /** Check if another employee has the same email (used during update) */
    boolean existsByEmailAndIdNot(String email, Long id);

    /** Find employee by email */
    Optional<Employee> findByEmail(String email);

    /** Find all employees in a specific department */
    List<Employee> findByDepartment(String department);

    /** Search employees by name or email (case-insensitive, paginated) */
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.email)     LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Employee> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    /** Get all employees with pagination */
    Page<Employee> findAll(Pageable pageable);
}
