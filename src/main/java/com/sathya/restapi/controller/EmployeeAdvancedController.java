package com.sathya.restapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.service.EmployeeService;

@RestController
public class EmployeeAdvancedController {

	@Autowired
	EmployeeService employeeService;
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id)
	{
	   Employee employee = employeeService.getEmployeeById(id);
		
	   return ResponseEntity.ok(employee);					 
	}
}
