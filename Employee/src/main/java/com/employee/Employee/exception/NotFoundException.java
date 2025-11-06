package com.employee.Employee.exception;

public class NotFoundException extends  RuntimeException{

   public NotFoundException(String message){
       super(message);
   }
}
