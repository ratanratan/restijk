package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	public Employee saveEmployeeData(Employee employee) {
		
		  String dept = employee.getDept();
	        if(!dept.equalsIgnoreCase("HR") && !dept.equalsIgnoreCase("Dev") && !dept.equalsIgnoreCase("Test")) {
	            throw new RuntimeException("Dept is not valid");
	        }

	        // 2. Format Department: First letter capital
	        employee.setDept(capitalize(dept));

	        // 3. Calculate Bonus (10% if salary > 30k)
	       

	        // 4. Calculate PF (5%)
	        
	        // 6. Validate Gender: M or F
	      
	        // Save employee
	        return employeeRepository.save(employee);
	    }
			
	private String capitalize(String str) {
        if(str == null || str.isEmpty()) return str;
        return str.substring(0,1).toUpperCase() + str.substring(1).toLowerCase();
    }

	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		return employees;
	}

	public Employee getEmployeeById(Long id) {
		
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		
		return optionalEmp.orElseThrow(() ->  new EmployeeNotFoundException("Employee with ID " + id + " not found"));
	}

	public void deleteEmployeeById(Long id) {
		
		if(employeeRepository.existsById(id))
		{	employeeRepository.deleteById(id);
		}
		else
		{	throw new RuntimeException("The employee id "+id+" not Found");
		}
	}

	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		//based on the Id get the existing employee 
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		
		Employee existingEmp = optionalEmployee.orElseThrow(() ->  new EmployeeNotFoundException("Employee with ID " + id + " not found"));
		
		//update the existing employee with new update details 
		existingEmp.setName(updateEmployeeDetails.getName());
		existingEmp.setGender(updateEmployeeDetails.getGender());
		existingEmp.setDept(updateEmployeeDetails.getDept());
		existingEmp.setSalary(updateEmployeeDetails.getSalary());
				
		//save the  updated data.
		return employeeRepository.save(existingEmp);
		
	}

	public Employee updateSpecificEmpData(Long id, Map<String, Object> updateDetails) {
		// Based on the id get the employee 
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);
		
		Employee existingEmp = optionalEmployee.orElseThrow(() -> new RuntimeException("Emp nnot found with id "+id));
		
// update the existing employee with new detaiks   name,salary 
		
		updateDetails.forEach((k,v)->{
				switch(k)
				{
					case "name": existingEmp.setName((String)v);
								 break; 
					case "salary": existingEmp.setSalary((Double)v);
									break; 
					case "dept": existingEmp.setDept((String)v);
									break; 
					case "gender": existingEmp.setGender((String)v);
										break; 
					default: throw new IllegalArgumentException("The argument not available"); 
				}
		   }	
		);	
		
		return employeeRepository.save(existingEmp);
	}
}



















