package xyz.leobellier.profitcalculationbackend.income.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import xyz.leobellier.profitcalculationbackend.income.entity.ShipmentIncome;

import java.math.BigDecimal;


public interface ShipmentIncomeRepository extends JpaRepository<ShipmentIncome, Long> {
    boolean existsByShipmentId(Long shipmentId);

    @Query("""
           SELECT COALESCE(SUM(i.amount), 0)
           FROM ShipmentIncome i
           WHERE i.shipment.id = :shipmentId
           """)
    BigDecimal sumAmountByShipmentId(Long shipmentId);
}