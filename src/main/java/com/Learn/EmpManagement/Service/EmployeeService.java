package com.Learn.EmpManagement.Service;

import java.util.List;

import com.Learn.EmpManagement.DTO.EmployeeDto;

public interface EmployeeService {

	EmployeeDto createEmploye(EmployeeDto employeeDto);
	EmployeeDto getEmployeeById(Long employeeId);
	List<EmployeeDto> getAllEmployees();
	EmployeeDto updateEmployeeById(Long EmployeeId, EmployeeDto updatedEmployee);
	void deleteEmployeeById(Long EmployeeId);
}
