package com.lms.service;

import com.lms.entity.Employee;
import com.lms.exceptions.EmployeeIdAlreadyExistsException;
import com.lms.exceptions.EmployeeNotFoundException;
import com.lms.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
        
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
    }


    @Override
    public Employee saveEmployee(Employee employee) throws EmployeeIdAlreadyExistsException {
    	 if (employee.getId() != null && employeeRepository.existsById(employee.getId())) {
    	        throw new EmployeeIdAlreadyExistsException("Employee ID already exists: " + employee.getId());
    	    }
    	 if (employeeRepository.findByEmail(employee.getEmail()) != null) {
    	        throw new EmployeeIdAlreadyExistsException("Employee with email already exists: " + employee.getEmail());
    	    }
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
//    @Override
//    public Employee updateLeaveBalance(Long id, Employee updatedEmployee) {
//        Employee emp = getEmployeeById(id);
//
//        emp.setCasualLeaveBalance(updatedEmployee.getCasualLeaveBalance());
//        emp.setSickLeaveBalance(updatedEmployee.getSickLeaveBalance());
//        emp.setAnnualLeaveBalance(updatedEmployee.getAnnualLeaveBalance());
//
//        return employeeRepository.save(emp);
//    }
    @Override
    public Employee authenticate(String email, String password) {
        return employeeRepository.findByEmailAndPassword(email, password)
            .orElseThrow(() -> new EmployeeNotFoundException("Invalid email or password"));
    }

	@Override
	public Employee updateLeaveBalance(Long id, Employee updatedEmployee) {
		// TODO Auto-generated method stub
		return null;
	}


}
