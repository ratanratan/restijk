package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService; 
	
	
	@PostConstruct
	public void init()
	{
		System.out.println("initialixation metood exeuted once initiaition"); 
	}
	
	@PreDestroy
	public void destroy()
	{	System.out.println("This is destroying method for destruction purpose"); 
	}
	
	
	
	
	
	
	
	
	
	
	
//	@GetMapping("/greet")
//	public String greeting()
//	{	return "Welcome to REST Apis.....";
//	}	

	
	@PostMapping
    public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
         
Employee savedEmployee = employeeService.saveEmployeeData(employee);
         
         return ResponseEntity.status(HttpStatus.CREATED)
         				.header("info", "data saved succesfully")
         				.body(savedEmployee);
	 }
	
	
	@GetMapping
	public ResponseEntity<List<Employee>> getEmployees()
	{
		List<Employee> employees = employeeService.getAllEmployees();
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data retried sucecssfully...")
							 .body(employees);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id)
	{
	Employee employee = employeeService.getEmployeeById(id);
		
		return ResponseEntity.ok(employee);					 
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") Long id)
	{
		employeeService.deleteEmployeeById(id); 
		
		return ResponseEntity.noContent().build();	
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,@RequestBody Employee updateEmployeeDetails)
	{
		Employee employee = employeeService.updateEmployeeById(id, updateEmployeeDetails);
		
		return ResponseEntity.status(HttpStatus.OK)
					  .header("info", "date updated successfully")
					  .body(employee);
	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateSpicificData(@PathVariable("id") Long id,@RequestBody Map<String, Object> updateDetails)
	{
		Employee  employee = employeeService.updateSpecificEmpData(id,updateDetails);
		
		return ResponseEntity.status(HttpStatus.OK)
					  .header("info", "partial updation done")
					  .body(employee);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}















