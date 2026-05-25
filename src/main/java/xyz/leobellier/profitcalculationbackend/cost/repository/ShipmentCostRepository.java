package xyz.leobellier.profitcalculationbackend.cost.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import xyz.leobellier.profitcalculationbackend.cost.entity.ShipmentCost;

import java.math.BigDecimal;

public interface ShipmentCostRepository extends JpaRepository<ShipmentCost, Long> {

    boolean existsByShipmentId(Long shipmentId);

    @Query("""
           SELECT COALESCE(SUM(c.amount), 0)
           FROM ShipmentCost c
           WHERE c.shipment.id = :shipmentId
           """)
    BigDecimal sumAmountByShipmentId(Long shipmentId);
}
