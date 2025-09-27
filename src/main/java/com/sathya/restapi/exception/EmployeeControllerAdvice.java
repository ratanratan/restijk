package com.sathya.restapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.models.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	   
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .header("error info", "the employee not found")
							 .body(apiErrorResponse);	
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handlingmethodargs(MethodArgumentNotValidException ex)
	{
		//in this map put all error messages 
		Map<String, String> errorMessages = new HashMap<>(); 
		
		ex.getBindingResult()
		  .getAllErrors()
		  .forEach( error->{
			  //Get the error message 
			  String message = error.getDefaultMessage();
			  
			  //get the error filed name 
			  String fieldName =  ((FieldError)error).getField();
			  
			  //putting the filedname & message into map 
			  errorMessages.put(fieldName, message);
		  
		  });
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("error info", "vaidations are fail")
							 .body(errorMessages);
	}
	
	
	// what data we are going to give to client name : enter name
	// what format of the data   k:v 
	// To take the k:v then use map 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}