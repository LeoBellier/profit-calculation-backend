package xyz.leobellier.profitcalculationbackend.cost.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.leobellier.profitcalculationbackend.cost.entity.CostType;

import java.util.Optional;

public interface CostTypeRepository extends JpaRepository<CostType, Long> {
    Optional<CostType> findByName(String name);
}
