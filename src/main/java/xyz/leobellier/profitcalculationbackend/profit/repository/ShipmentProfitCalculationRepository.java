package xyz.leobellier.profitcalculationbackend.profit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.leobellier.profitcalculationbackend.profit.entity.ShipmentProfitCalculation;

public interface ShipmentProfitCalculationRepository extends JpaRepository<ShipmentProfitCalculation, Long> {
}
