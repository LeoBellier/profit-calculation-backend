package xyz.leobellier.profitcalculationbackend.profit.service;

import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationRequest;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;

public interface ProfitCalculationService {
    ProfitCalculationResponse calculate(ProfitCalculationRequest request);
}
