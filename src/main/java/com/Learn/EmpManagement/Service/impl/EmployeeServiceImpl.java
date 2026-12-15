
package com.Learn.EmpManagement.Service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Learn.EmpManagement.DTO.EmployeeDto;
import com.Learn.EmpManagement.Entity.Employee;
import com.Learn.EmpManagement.Exception.ResourceNotFoundException;
import com.Learn.EmpManagement.Mapper.EmployeeMapper;
import com.Learn.EmpManagement.Repository.EmployeeRepository;
import com.Learn.EmpManagement.Service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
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
        List<Employee> employees = employeeRepository.findAll();
        return EmployeeMapper.mapToAllEmployeeDto(employees);
    }

    @Override
    public List<EmployeeDto> searchEmployees(String keyword) {
        List<Employee> employees = employeeRepository.searchEmployees(keyword);
        return EmployeeMapper.mapToAllEmployeeDto(employees);
    }

    @Override
    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto updatedEmployee) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with given ID: " + employeeId));

        employee.setFirstname(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setRole(updatedEmployee.getRole());
        employee.setDepartment(updatedEmployee.getDepartment());

        Employee updatedEmp = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(updatedEmp);
    }

    @Override
    public void deleteEmployeeById(Long employeeId) {

        employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with given ID: " + employeeId));

        employeeRepository.deleteById(employeeId);
    }
}
