// src/main/java/com/example/hotelplan/mapper/HotelPlanMapper.java
package com.example.hotelplan.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.example.hotelplan.entity.HotelPlan;
import com.example.hotelplan.form.SearchForm;

@Mapper
public interface HotelPlanMapper {

    @Select("""
        SELECT
          p.plan_id,
          p.plan_name,
          p.capacity,
          p.price,
          h.hotel_id,
          h.hotel_name,
          h.prefecture_id,
          h.access,
          h.image_pass,
          EXISTS (
            SELECT 1 FROM favorites f
            WHERE f.plan_id = p.plan_id AND f.user_id = #{userId}
          ) AS is_favorite
        FROM plans p
        JOIN hotels h       ON h.hotel_id = p.hotel_id
        JOIN prefectures pr ON pr.prefecture_id = h.prefecture_id
        WHERE
          /* キーワード（空文字も無視） */
          (
            #{searchForm.keyword} IS NULL OR #{searchForm.keyword} = ''
            OR p.plan_name LIKE CONCAT('%', #{searchForm.keyword}, '%')
            OR h.hotel_name LIKE CONCAT('%', #{searchForm.keyword}, '%')
          )
          /* 都道府県（未指定ならスキップ） */
          AND (
            #{searchForm.prefectureId} IS NULL
            OR pr.prefecture_id = #{searchForm.prefectureId}
          )
          /*宿泊人数*/
          AND (
            #{searchForm.numberOfGuests} IS NULL
            OR p.capacity >= #{searchForm.numberOfGuests}
          )
          /* 空き判定：日付が両方入っている時だけ適用 */
          AND (
            #{searchForm.checkInDate} IS NULL OR #{searchForm.checkOutDate} IS NULL
            OR NOT EXISTS (
              SELECT 1 FROM reservations r
              WHERE r.plan_id = p.plan_id
                AND r.check_in_date  < #{searchForm.checkOutDate}
                AND r.check_out_date > #{searchForm.checkInDate}
            )
          )
        ORDER BY p.plan_id DESC
        """)
    List<HotelPlan> findHotelPlans(@Param("searchForm") SearchForm searchForm,
            @Param("userId") int userId);

    //ホテルプラン予約機能
    @Select("""
                SELECT
                p.plan_id,
                p.plan_name,
                p.capacity,
                p.price,
                h.hotel_id,
                h.hotel_name
                from plans p
                JOIN hotels h On h.hotel_id = p.hotel_id
                where p.plan_id = #{planId}
            """)
    HotelPlan getPlanDetails(int planId);
}
