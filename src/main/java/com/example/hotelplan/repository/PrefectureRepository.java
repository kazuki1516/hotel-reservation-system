package com.example.hotelplan.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.hotelplan.entity.Prefecture;
import com.example.hotelplan.mapper.PrefectureMapper;

@Repository
public class PrefectureRepository {
  private final PrefectureMapper prefectureMapper;

  public PrefectureRepository(PrefectureMapper prefectureMapper){
    this.prefectureMapper = prefectureMapper;
  }

  public List<Prefecture> findAll(){
    return prefectureMapper.findAll();
  }
  
}
