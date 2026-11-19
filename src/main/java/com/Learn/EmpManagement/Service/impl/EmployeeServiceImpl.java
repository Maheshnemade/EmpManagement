package com.Learn.EmpManagement.Service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Learn.EmpManagement.DTO.EmployeeDto;
import com.Learn.EmpManagement.Entity.Employee;
import com.Learn.EmpManagement.Exception.ResourceNotFoundException;
import com.Learn.EmpManagement.Mapper.EmployeeMapper;
import com.Learn.EmpManagement.Repository.EmployeeRepository;
import com.Learn.EmpManagement.Service.EmployeeService;


@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}



	@Override
	public EmployeeDto createEmploye(EmployeeDto employeeDto) {
		Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		Employee savedEmployee = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
	}



	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {

	    Employee employee = employeeRepository.findById(employeeId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "Employee not found with id: " + employeeId));

	    return EmployeeMapper.mapToEmployeeDto(employee);
	}



	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employee = employeeRepository.findAll();
		return EmployeeMapper.mapToAllEmployeeDto(employee);
	}



	@Override
	public EmployeeDto updateEmployeeById(Long EmployeeId, EmployeeDto updatedEmployee) {
		Employee employee = employeeRepository.findById(EmployeeId).orElseThrow(
				() -> new ResourceNotFoundException("Employee not found with given ID"+ EmployeeId));
		
		employee.setFirstname(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setEmail(updatedEmployee.getEmail());
		
		Employee updatedEmp = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updatedEmp);
	}



	@Override
	public void deleteEmployeeById(Long EmployeeId) {
		Employee employee = employeeRepository.findById(EmployeeId).orElseThrow(
				() -> new ResourceNotFoundException("Employee not found with given ID"+ EmployeeId));
		employeeRepository.deleteById(EmployeeId);
	
	}
	
}
