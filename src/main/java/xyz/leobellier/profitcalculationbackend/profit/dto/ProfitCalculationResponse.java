package xyz.leobellier.profitcalculationbackend.profit.dto;

import xyz.leobellier.profitcalculationbackend.profit.entity.ProfitResultType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProfitCalculationResponse(
        Long calculationId,
        String trackingNumber,
        String customer,
        BigDecimal totalIncome,
        BigDecimal totalCost,
        BigDecimal profitOrLoss,
        ProfitResultType resultType,
        String currency,
        LocalDateTime date
) {
}
