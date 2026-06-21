package com.jsp.databaseproject.springbootcrud_app.exception;

public class InvalidId extends RuntimeException{

private String msg="Invalid id";
	@Override
	public String getMessage() {
		return msg;
	}
}
