package com.badal.employeemanagement.service;

import java.util.List;

import com.badal.employeemanagement.model.Employee;

public interface EmployeeService {
	List<Employee> getAllEmployees();
	void saveEmployee(Employee employee);
	Employee getEmployeeById(long id);
	void deleteEmployeeById(long id);
	List<Employee> getEmployeesByDepartment(String department);
}
