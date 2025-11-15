package com.example.hotelplan.form;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ReservationForm {
  private int reservationId;
  private String lastKana;
  private String firstKana;
  private String lastName;
  private String firstName;
  private String phone;
  private String zipFirst3;
  private String zipLast4;
  private String address;
  private int planId;
  private LocalDate checkInDate;
  private LocalDate checkOutDate;
  private long totalPrice;
  private int guests;
  
}
