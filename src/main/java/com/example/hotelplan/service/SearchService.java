package com.example.hotelplan.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.entity.Prefecture;
import com.example.hotelplan.form.SearchForm;
import com.example.hotelplan.repository.HotelPlanRepository;
import com.example.hotelplan.repository.PrefectureRepository;

@Service
public class SearchService {
  private final HotelPlanRepository hotelPlanRepository;
  private final PrefectureRepository prefectureRepository;

  public SearchService(HotelPlanRepository hotelPlanRepository, PrefectureRepository prefectureRepository) {
    this.hotelPlanRepository = hotelPlanRepository;
    this.prefectureRepository = prefectureRepository;
  }

  public List<HotelPlan> searchHotelPlans(SearchForm searchForm, int userId) {

    LocalDate checkInDate = searchForm.getCheckInDate();
    LocalDate checkOutDate = searchForm.getCheckOutDate();

    if(!checkInDate.isBefore(checkOutDate)) {
      throw new IllegalArgumentException("検索条件エラー：チェックイン日はチェックアウト日の前日より前にしてください。");
    }
    return hotelPlanRepository.searchHotelPlans(searchForm, userId);
  }

  public List<Prefecture> getPrefectureAll(){
    return prefectureRepository.findAll();
  }
}
