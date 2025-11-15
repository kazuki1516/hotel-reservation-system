package com.example.hotelplan.repository;

import java.time.LocalDate;

import org.springframework.stereotype.Repository;

import com.example.hotelplan.entity.Reservation;
import com.example.hotelplan.form.ReservationForm;
import com.example.hotelplan.mapper.ReservationMapper;

@Repository
public class ReservationRepository {

    private final ReservationMapper reservationMapper;

    public ReservationRepository(ReservationMapper reservationMapper) {
        this.reservationMapper = reservationMapper;
    }

    // ホテルプラン予約機能
    public void insert(ReservationForm r, int userId) {
        reservationMapper.insert(r, userId);
    }

    public int selectPlanStatus(int planId, LocalDate checkInDate, LocalDate checkOutDate) {
        return reservationMapper.selectPlanStatus(planId, checkInDate, checkOutDate);
    }

    //予約キャンセル機能
    public Reservation findReservationByReservationId(int reservationId) {
        return reservationMapper.findReservationByReservationId(reservationId);
    }

    public Reservation findCancelReservationByReservationId(int reservationId) {
        return reservationMapper.findCancelReservationByReservationId(reservationId);
    }

    public int updateCancelStatus(int reservationId) {
        return reservationMapper.updateCancelStatus(reservationId);
    }
}
