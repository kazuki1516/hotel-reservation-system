package com.example.hotelplan.entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Reservation {
  private Long reservationId;
  private String lastKana;
  private String firstKana;
  private String lastName;
  private String firstName;
  private String phone;
  private String zipFirst3;
  private String zipLast4;
  private String address;
  private int planId;
  private String planName;
  private String hotelName;
  private LocalDate checkInDate;
  private LocalDate checkOutDate;
  private int guests;
  private long totalPrice;

  
}
