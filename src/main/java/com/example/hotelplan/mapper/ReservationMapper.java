package com.example.hotelplan.mapper;

import java.time.LocalDate;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.hotelplan.entity.Reservation;
import com.example.hotelplan.form.ReservationForm;

@Mapper
public interface ReservationMapper {

    //ホテルプラン予約機能
    @Insert("""
                INSERT INTO reservations(
                  user_id, plan_id, check_in_date, check_out_date,
                  last_name, first_name, last_kana, first_kana,
                  phone, zip_first3, zip_last4, address ,guests, total_price, canceled
                )
                VALUES (
                  #{userId},
                  #{r.planId},
                  #{r.checkInDate},
                  #{r.checkOutDate},
                  #{r.lastName},
                  #{r.firstName},
                  #{r.lastKana},
                  #{r.firstKana},
                  #{r.phone},
                  #{r.zipFirst3},
                  #{r.zipLast4},
                  #{r.address},
                  #{r.guests},
                  #{r.totalPrice},
                  FALSE
                )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "r.reservationId")
    int insert(@Param("r") ReservationForm r, @Param("userId") int userId);

    @Select("""
                SELECT
                count(*)
                FROM 
                reservations
                WHERE
                reservations.plan_id = #{planId}
                AND
                reservations.check_in_date < #{checkOutDate} AND reservations.check_out_date > #{checkInDate}
            """)
    int selectPlanStatus(int planId, LocalDate checkInDate, LocalDate checkOutDate);

    //予約キャンセル機能
    @Select("""
                select
                p.plan_name,
                h.hotel_name,
                r.check_in_date,
                r.check_out_date,
                r.guests,
                r.total_price,
                r.reservation_id
                from reservations as r
                join plans as p on p.plan_id = r.plan_id
                join hotels as h on p.hotel_id = h.hotel_id
                where 
                r.reservation_id = #{reservationId}
            """)
    Reservation findReservationByReservationId(int reservationId);

    @Select("""
                select
                p.plan_name,
                h.hotel_name,
                r.check_in_date,
                r.check_out_date,
                r.guests,
                r.total_price,
                r.reservation_id
                from reservations as r
                join plans as p on p.plan_id = r.plan_id
                join hotels as h on p.hotel_id = h.hotel_id
                where 
                r.reservation_id = #{reservationId}
                and 
                canceled = FALSE
            """)
    Reservation findCancelReservationByReservationId(int reservationId);

    @Update("""
                update
                reservations
                set 
                canceled = TRUE
                where 
                reservation_id = #{reservationId}
                """)
    int updateCancelStatus(int reservationId);
}
