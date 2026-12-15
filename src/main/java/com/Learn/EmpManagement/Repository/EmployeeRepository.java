
package com.Learn.EmpManagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Learn.EmpManagement.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
            SELECT e FROM Employee e
            WHERE LOWER(e.firstname) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(CONCAT(e.firstname, ' ', e.lastName))
                    LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(e.role) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(e.department) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<Employee> searchEmployees(@Param("keyword") String keyword);
}
