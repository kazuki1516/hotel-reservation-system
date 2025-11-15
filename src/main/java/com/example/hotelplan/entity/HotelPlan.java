package com.example.hotelplan.entity;

import lombok.Data;

@Data
public class HotelPlan {
  private int planId;
  private String planName;
  private String roomType;
  private int capacity;
  private int price;
  private String bedType;
  private String mealType;
  private int hotelId;
  private String hotelName;
  private int prefectureId;
  private String access;
  private String imagePass;
  private boolean isFavorite;
}
