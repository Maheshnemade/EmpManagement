package com.Learn.EmpManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Learn.EmpManagement.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	
}
