package com.lms.service;

import com.lms.entity.Employee;
import com.lms.exceptions.EmployeeIdAlreadyExistsException;
import com.lms.exceptions.EmployeeNotFoundException;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id) throws EmployeeNotFoundException,EmployeeIdAlreadyExistsException;

    Employee saveEmployee(Employee employee) throws EmployeeIdAlreadyExistsException;

    void deleteEmployee(Long id);

	Employee updateLeaveBalance(Long id, Employee updatedEmployee);
	
	Employee authenticate(String email, String password);



}
