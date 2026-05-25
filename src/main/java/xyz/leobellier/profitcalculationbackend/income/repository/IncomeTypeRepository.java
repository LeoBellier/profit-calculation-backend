package xyz.leobellier.profitcalculationbackend.income.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.leobellier.profitcalculationbackend.income.entity.IncomeType;

import java.util.Optional;

public interface IncomeTypeRepository extends JpaRepository<IncomeType, Long> {

    boolean existsByName(String name);

    Optional<IncomeType> findByName(String name);
}
