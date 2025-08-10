package com.lms.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.lms.entity.Employee;
import com.lms.exceptions.EmployeeIdAlreadyExistsException;
import com.lms.exceptions.EmployeeNotFoundException;
import com.lms.payload.LoginRequest;
import com.lms.repository.EmployeeRepository;
import com.lms.service.EmployeeService;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {
  @Autowired
  private EmployeeService employeeService;
  
  @Autowired
  private EmployeeRepository employeeRepository;
  
  @GetMapping("/employee")
  public List<Employee> getAllEmployees(){
	return employeeService.getAllEmployees();
	  
  }
  @GetMapping("/{id}")
  public ResponseEntity<String> getEmployeeById(@PathVariable Long id) throws EmployeeNotFoundException, EmployeeIdAlreadyExistsException {
       employeeService.getEmployeeById(id);
       return new ResponseEntity<String>("Employee found ...",HttpStatus.OK); 
  }

//  @PostMapping
//  public ResponseEntity<String> saveEmployee(@RequestBody Employee employee) throws EmployeeIdAlreadyExistsException {
//       employeeService.saveEmployee(employee);
//       return new ResponseEntity<String>("Employee has been added successfully...",HttpStatus.OK); 
//  }

//  @DeleteMapping("/{id}")
//  public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
//      employeeService.deleteEmployee(id);
//      return new ResponseEntity<String>("Employee details has been deleted .....",HttpStatus.OK); 
//  }
//  
  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
      Employee employee = employeeRepository.findByEmail(loginRequest.getEmail());
      if (employee == null) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email");
      }

      if (!employee.getPassword().equals(loginRequest.getPassword())) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password");
      }

      return ResponseEntity.ok(employee);
  }

  @PostMapping("/employees")
  public ResponseEntity<Employee> register(@RequestBody Employee employee) {
      Employee savedEmployee = employeeRepository.save(employee);
      return ResponseEntity.ok(savedEmployee);
  }


}
