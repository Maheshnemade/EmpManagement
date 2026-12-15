
package com.Learn.EmpManagement.Repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import com.Learn.EmpManagement.Entity.Employee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp() {
        employeeRepository.saveAll(List.of(
                new Employee(0L, "Alex", "Morgan",
                        "alex.morgan@example.com",
                        "Software Engineer", "Engineering"),

                new Employee(0L, "Jordan", "Smith",
                        "jordan.smith@example.com",
                        "Product Manager", "Product"),

                new Employee(0L, "Taylor", "Brown",
                        "taylor.brown@example.com",
                        "QA Engineer", "Quality Assurance")
        ));
    }

    // TEST 1: Search by first name.
    @Test
    void searchEmployees_ShouldFindByFirstName() {
        List<Employee> results = employeeRepository.searchEmployees("Alex");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getFirstname()).isEqualTo("Alex");
    }

    // TEST 2: Search by last name.
    @Test
    void searchEmployees_ShouldFindByLastName() {
        List<Employee> results = employeeRepository.searchEmployees("Smith");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getLastName()).isEqualTo("Smith");
    }

    // TEST 3: Search by email.
    @Test
    void searchEmployees_ShouldFindByEmail() {
        List<Employee> results =
                employeeRepository.searchEmployees("jordan.smith@example.com");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getEmail())
                .isEqualTo("jordan.smith@example.com");
    }

    // TEST 4: Search by full name.
    @Test
    void searchEmployees_ShouldFindByFullName() {
        List<Employee> results = employeeRepository.searchEmployees("Jordan Smith");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getFirstname()).isEqualTo("Jordan");
    }

    // TEST 5: Search without case sensitivity.
    @Test
    void searchEmployees_ShouldIgnoreCase() {
        List<Employee> results = employeeRepository.searchEmployees("ALEX");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getFirstname()).isEqualTo("Alex");
    }

    // TEST 6: Support partial matching.
    @Test
    void searchEmployees_ShouldSupportPartialMatching() {
        List<Employee> results = employeeRepository.searchEmployees("lex");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getFirstname()).isEqualTo("Alex");
    }

    // TEST 7: Search by role/designation.
    @Test
    void searchEmployees_ShouldFindByRole() {
        List<Employee> results =
                employeeRepository.searchEmployees("Software Engineer");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getRole()).isEqualTo("Software Engineer");
    }

    // TEST 8: Search by department.
    @Test
    void searchEmployees_ShouldFindByDepartment() {
        List<Employee> results =
                employeeRepository.searchEmployees("Engineering");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getDepartment()).isEqualTo("Engineering");
    }

    // TEST 9: Search role and department without case sensitivity.
    @Test
    void searchEmployees_ShouldIgnoreCaseForRoleAndDepartment() {
        List<Employee> roleResults =
                employeeRepository.searchEmployees("software engineer");

        List<Employee> departmentResults =
                employeeRepository.searchEmployees("engineering");

        assertThat(roleResults).hasSize(1);
        assertThat(departmentResults).hasSize(1);
    }

    // TEST 10: Return empty list when no employee matches.
    @Test
    void searchEmployees_ShouldReturnEmptyList_WhenNoMatchFound() {
        List<Employee> results = employeeRepository.searchEmployees("Unknown");

        assertThat(results).isEmpty();
    }
}
