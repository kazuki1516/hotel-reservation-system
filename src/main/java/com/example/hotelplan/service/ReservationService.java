package com.example.hotelplan.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.entity.Reservation;
import com.example.hotelplan.exception.BusinessException;
import com.example.hotelplan.exception.DateInverseException;
import com.example.hotelplan.exception.PlanFreeNoException;
import com.example.hotelplan.form.ReservationForm;
import com.example.hotelplan.repository.HotelPlanRepository;
import com.example.hotelplan.repository.ReservationRepository;

@Service
public class ReservationService {
  private final ReservationRepository reservationRepository;
  private final HotelPlanRepository hotelPlanRepository;

  public ReservationService(ReservationRepository reservationRepository, HotelPlanRepository hotelPlanRepository) {
    this.reservationRepository = reservationRepository;
    this.hotelPlanRepository = hotelPlanRepository;
  }

  //ホテルプラン予約機能
  public HotelPlan getPlanDetails(int planId) {
    return hotelPlanRepository.getPlanDetails(planId);
  }

  public void create(ReservationForm reservationForm, int userId) {
    if(reservationForm.getCheckOutDate().isBefore(reservationForm.getCheckInDate())){
      throw new DateInverseException("チェックイン日をチェックアウト日の前日より前にしてください。");
    }
    int overlap = reservationRepository.selectPlanStatus(reservationForm.getPlanId(), reservationForm.getCheckInDate(), reservationForm.getCheckOutDate());
    if(overlap >= 1) {
      throw new PlanFreeNoException("指定された日程は満室になっています。");
    }
    reservationRepository.insert(reservationForm, userId);
  }
  
  //予約キャンセル機能
  public Reservation findReservationsByReservationId(int reservationId){
    return reservationRepository.findReservationByReservationId(reservationId);
  }

  public int cancelReservation(int reservationId){
    Reservation reservation = reservationRepository.findCancelReservationByReservationId(reservationId);
    if(reservation == null){
      throw new BusinessException("この予約はすでにキャンセルされています。");
    }
    LocalDateTime now = LocalDateTime.now();
    LocalDate checkInDate = reservation.getCheckInDate();
    LocalDateTime cancelDeadline = checkInDate.minusDays(1).atTime(23, 59);

    if(now.isAfter(cancelDeadline)){
      throw new BusinessException("予約のキャンセルは前日23:59までです。");
    }
    return reservationRepository.updateCancelStatus(reservationId);
  }
}
