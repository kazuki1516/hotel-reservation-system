package com.example.hotelplan.exception.handler;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.hotelplan.exception.ExistsEmailException;


@ControllerAdvice
public class RegisterExceptionHandler {
  @ExceptionHandler(ExistsEmailException.class)
  public String handleEmailNotFoundException(ExistsEmailException e, RedirectAttributes redirectAttributes) {
    redirectAttributes.addFlashAttribute("error_email_already_exist", "すでにメールアドレスが登録されています");
    return "redirect:/register";
  }
  
}
