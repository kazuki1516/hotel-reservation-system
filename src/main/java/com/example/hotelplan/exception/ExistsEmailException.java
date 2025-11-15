package com.example.hotelplan.exception;

public class ExistsEmailException extends RuntimeException {
  public ExistsEmailException(String message){
    super(message);
  }
  
}
