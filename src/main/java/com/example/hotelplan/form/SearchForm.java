package com.example.hotelplan.form;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SearchForm {

    private String keyword;
    private Integer prefectureId;
    private Integer numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

}
