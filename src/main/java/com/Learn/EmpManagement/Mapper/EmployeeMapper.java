
package com.Learn.EmpManagement.Mapper;

import java.util.List;

import com.Learn.EmpManagement.DTO.EmployeeDto;
import com.Learn.EmpManagement.Entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstname(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getRole(),
                employee.getDepartment()
        );
    }

    public static Employee mapToEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail(),
                employeeDto.getRole(),
                employeeDto.getDepartment()
        );
    }

    public static List<EmployeeDto> mapToAllEmployeeDto(
            List<Employee> employees) {

        return employees.stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .toList();
    }
}
