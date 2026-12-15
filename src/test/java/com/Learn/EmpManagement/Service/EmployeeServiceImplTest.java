
package com.Learn.EmpManagement.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.Learn.EmpManagement.DTO.EmployeeDto;
import com.Learn.EmpManagement.Entity.Employee;
import com.Learn.EmpManagement.Exception.ResourceNotFoundException;
import com.Learn.EmpManagement.Repository.EmployeeRepository;
import com.Learn.EmpManagement.Service.impl.EmployeeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;

    @BeforeEach
    void setUp() {

        employee = new Employee();

        employee.setId(1L);
        employee.setFirstname("Alex");
        employee.setLastName("Morgan");
        employee.setEmail("alex.morgan@example.com");
        employee.setRole("Software Engineer");
        employee.setDepartment("Engineering");
    }

    // TEST 1: Employee exists.
    @Test
    void getEmployeeById_ShouldReturnEmployee_WhenEmployeeExists() {

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        var result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("Alex", result.getFirstName());
        assertEquals("Morgan", result.getLastName());
        assertEquals("alex.morgan@example.com", result.getEmail());
        assertEquals("Software Engineer", result.getRole());
        assertEquals("Engineering", result.getDepartment());

        verify(employeeRepository, times(1)).findById(1L);
    }

    // TEST 2: Employee does not exist.
    @Test
    void getEmployeeById_ShouldThrowException_WhenEmployeeDoesNotExist() {

        when(employeeRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(100L)
        );

        verify(employeeRepository, times(1)).findById(100L);
    }

    // TEST 3: Search returns matching employees with all fields mapped.
    @Test
    void searchEmployees_ShouldReturnMatchingEmployees() {

        when(employeeRepository.searchEmployees("Alex"))
                .thenReturn(List.of(employee));

        List<EmployeeDto> result =
                employeeService.searchEmployees("Alex");

        assertNotNull(result);
        assertEquals(1, result.size());

        EmployeeDto employeeDto = result.get(0);

        assertEquals(1L, employeeDto.getId());
        assertEquals("Alex", employeeDto.getFirstName());
        assertEquals("Morgan", employeeDto.getLastName());
        assertEquals("alex.morgan@example.com", employeeDto.getEmail());
        assertEquals("Software Engineer", employeeDto.getRole());
        assertEquals("Engineering", employeeDto.getDepartment());

        verify(employeeRepository, times(1))
                .searchEmployees("Alex");
    }

    // TEST 4: Search returns an empty list when no employees match.
    @Test
    void searchEmployees_ShouldReturnEmptyList_WhenNoMatchesFound() {

        when(employeeRepository.searchEmployees("Unknown"))
                .thenReturn(List.of());

        List<EmployeeDto> result =
                employeeService.searchEmployees("Unknown");

        assertNotNull(result);
        assertEquals(0, result.size());

        verify(employeeRepository, times(1))
                .searchEmployees("Unknown");
    }

    // TEST 5: Search passes the keyword to the repository.
    @Test
    void searchEmployees_ShouldPassKeywordToRepository() {

        when(employeeRepository.searchEmployees("alex"))
                .thenReturn(List.of(employee));

        employeeService.searchEmployees("alex");

        verify(employeeRepository).searchEmployees("alex");
    }
}
