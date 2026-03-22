package com.resto.analyticsservice.repository;

import com.resto.analyticsservice.entity.SalesEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SalesEventRepository extends JpaRepository<SalesEvent, String> {

    @Query("SELECT s FROM SalesEvent s WHERE DATE(s.saleTime) BETWEEN :from AND :to")
    List<SalesEvent> findByDateRange(@Param("from") LocalDate from, @Param("to") LocalDate to);

    @Query("""
        SELECT new com.resto.analyticsservice.repository.DailySalesReport(
            FUNCTION('DATE', s.saleTime),
            s.category,
            SUM(s.price * s.quantity),
            COUNT(DISTINCT s.orderId)
        )
        FROM SalesEvent s
        WHERE DATE(s.saleTime) BETWEEN :from AND :to
        GROUP BY FUNCTION('DATE', s.saleTime), s.category
        ORDER BY FUNCTION('DATE', s.saleTime) DESC
        """)
    List<DailySalesReport> getDailySalesReport(
            @Param("from") LocalDate from,
            @Param("to") LocalDate to);
}