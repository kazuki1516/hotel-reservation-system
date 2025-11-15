package com.example.hotelplan.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.form.SearchForm;
import com.example.hotelplan.mapper.HotelPlanMapper;

@Repository
public class HotelPlanRepository {

    private final HotelPlanMapper hotelPlanMapper;

    public HotelPlanRepository(HotelPlanMapper hotelPlanMapper) {
        this.hotelPlanMapper = hotelPlanMapper;
    }

    //ホテルプラン検索機能
    public List<HotelPlan> searchHotelPlans(SearchForm searchForm, int userId) {
        return hotelPlanMapper.findHotelPlans(searchForm, userId);
    }

    //ホテルプラン予約機能
    public HotelPlan getPlanDetails(int planId) {
        return hotelPlanMapper.getPlanDetails(planId);
    }

}
