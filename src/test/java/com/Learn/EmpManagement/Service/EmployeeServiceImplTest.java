
package com.Learn.EmpManagement.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Learn.EmpManagement.Entity.Employee;
import com.Learn.EmpManagement.Exception.ResourceNotFoundException;
import com.Learn.EmpManagement.Repository.EmployeeRepository;
import com.Learn.EmpManagement.Service.impl.EmployeeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    // Mock repository: no actual database connection.
    @Mock
    private EmployeeRepository employeeRepository;

    // Real service object with mocked repository injected.
    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;

    // Runs before every test case.
    @BeforeEach
    void setUp() {

        employee = new Employee();

        employee.setId(1L);
        employee.setFirstname("Mahesh");
        employee.setLastName("Nemade");
        employee.setEmail("mahesh@gmail.com");
    }

    // TEST 1: Employee exists.
    @Test
    void getEmployeeById_ShouldReturnEmployee_WhenEmployeeExists() {

        // ARRANGE
        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        // ACT
        var result = employeeService.getEmployeeById(1L);

        // ASSERT
        assertNotNull(result);

        assertEquals("Mahesh", result.getFirstName());
        assertEquals("Nemade", result.getLastName());
        assertEquals("mahesh@gmail.com", result.getEmail());

        // VERIFY
        verify(employeeRepository, times(1)).findById(1L);
    }

    // TEST 2: Employee does not exist.
    @Test
    void getEmployeeById_ShouldThrowException_WhenEmployeeDoesNotExist() {

        // ARRANGE
        when(employeeRepository.findById(100L))
                .thenReturn(Optional.empty());

        // ACT + ASSERT
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(100L)
        );

        // VERIFY
        verify(employeeRepository, times(1)).findById(100L);
    }
}
