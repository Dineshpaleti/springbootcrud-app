package com.jsp.databaseproject.springbootcrud_app.exceptionhandler;

import java.net.http.HttpConnectTimeoutException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.databaseproject.springbootcrud_app.exception.InvalidId;

@RestControllerAdvice
public class MyApplicationExceptionHander {

	@ExceptionHandler(InvalidId.class)
	public ResponseEntity<String> invalidId(InvalidId id)
	{
		ResponseEntity<String> entity= new ResponseEntity<String>(id.getMessage(),HttpStatus.NOT_FOUND);
		return entity;
	}
}
