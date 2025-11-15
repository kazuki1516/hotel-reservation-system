package com.example.hotelplan.controller;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.entity.Reservation;
import com.example.hotelplan.exception.BusinessException;
import com.example.hotelplan.exception.DateInverseException;
import com.example.hotelplan.exception.PlanFreeNoException;
import com.example.hotelplan.form.ReservationForm;
import com.example.hotelplan.security.CustomUserDetails;
import com.example.hotelplan.service.ReservationService;

@Controller
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    //ホテルプラン予約機能
    @GetMapping("/reservation")
    public String showInputForm(
            @RequestParam int planId,
            @RequestParam LocalDate checkInDate,
            @RequestParam LocalDate checkOutDate,
            @RequestParam(required = false, defaultValue = "") String keyword,
            @RequestParam(required = false, defaultValue = "") Integer prefectureId,
            Model model) {
        ReservationForm reservationForm = new ReservationForm();
        reservationForm.setPlanId(planId);
        reservationForm.setCheckInDate(checkInDate);
        reservationForm.setCheckOutDate(checkOutDate);
        reservationForm.setGuests(1);

        HotelPlan plan = reservationService.getPlanDetails(reservationForm.getPlanId());
        model.addAttribute("plan", plan);
        long nights = 0;
        if (reservationForm.getCheckInDate() != null && reservationForm.getCheckOutDate() != null) {
            nights = ChronoUnit.DAYS.between(reservationForm.getCheckInDate(), reservationForm.getCheckOutDate());
        }
        model.addAttribute("keyword", keyword);
        model.addAttribute("prefectureId", prefectureId);
        model.addAttribute("nights", nights);
        model.addAttribute("reservationForm", reservationForm);
        return "reservation-input";
    }

    @PostMapping("/reservation/confirm")
    public String confirm(
            @ModelAttribute("reservationForm") ReservationForm reservationForm,
            @RequestParam(required = false, defaultValue = "") String keyword,
            @RequestParam(required = false, defaultValue = "") Integer prefectureId,
            Model model) {
        HotelPlan plan = reservationService.getPlanDetails(reservationForm.getPlanId());
        model.addAttribute("plan", plan);
        model.addAttribute("keyword", keyword);
        model.addAttribute("prefectureId", prefectureId);
        model.addAttribute("reservationForm", reservationForm);
        return "reservation-confirm";
    }

    @PostMapping("/reservation/edit")
    public String edit(@ModelAttribute("reservationForm") ReservationForm reservationForm, Model model) {
        HotelPlan plan = reservationService.getPlanDetails(reservationForm.getPlanId());
        model.addAttribute("plan", plan);
        model.addAttribute("reservationForm", reservationForm);
        return "reservation-input";
    }

    @PostMapping("/reservation/complete")
    public String complete(
            @ModelAttribute("reservationForm") ReservationForm reservationForm,
            @RequestParam(required = false, defaultValue = "") String keyword,
            @RequestParam(required = false, defaultValue = "") Integer prefectureId,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            reservationService.create(reservationForm, userDetails.getUserId());
            model.addAttribute("keyword", keyword);
            model.addAttribute("prefectureId", prefectureId);
            model.addAttribute("reservationForm", reservationForm);
            return "reservation-complete";
        } catch (DateInverseException e) {
            HotelPlan plan = reservationService.getPlanDetails(reservationForm.getPlanId());
            model.addAttribute("plan", plan);
            model.addAttribute("keyword", keyword);
            model.addAttribute("prefectureId", prefectureId);
            model.addAttribute("reservationForm", reservationForm);
            model.addAttribute("errorMessage1", e.getMessage());
            return "reservation-confirm";

        } catch (PlanFreeNoException e) {
            HotelPlan plan = reservationService.getPlanDetails(reservationForm.getPlanId());
            model.addAttribute("plan", plan);
            model.addAttribute("keyword", keyword);
            model.addAttribute("prefectureId", prefectureId);
            model.addAttribute("reservationForm", reservationForm);
            model.addAttribute("errorMessage2", e.getMessage());
            return "reservation-confirm";
        }

    }

    // 予約キャンセル機能
    @GetMapping("/history/{reservationId}")
    public String findReservationByReservationId(@PathVariable int reservationId, Model model) {
        Reservation plan = reservationService.findReservationsByReservationId(reservationId);
        model.addAttribute("reservation", plan);
        model.addAttribute("reservationId", reservationId);
        return "history-check";
    }

    @PostMapping("/history/{reservationId}/confirm")
    public String cancelReservation(@PathVariable int reservationId, Model model) {
        try {
            reservationService.cancelReservation(reservationId);
            model.addAttribute("reservationId", reservationId);
            model.addAttribute("reservationId", reservationId);
            return "history-confirm";
        } catch (BusinessException e) {
            Reservation plan = reservationService.findReservationsByReservationId(reservationId);
            model.addAttribute("reservation", plan);
            model.addAttribute("reservationId", reservationId);
            model.addAttribute("errorMessage", e.getMessage());
            return "history-check";
        }
    }

}
