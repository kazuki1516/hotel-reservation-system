// com/example/hotelplan/mapper/PrefectureMapper.java
package com.example.hotelplan.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.hotelplan.entity.Prefecture;

@Mapper
public interface PrefectureMapper {

    @Select("SELECT * FROM prefectures")
    List<Prefecture> findAll();
}
