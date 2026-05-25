package xyz.leobellier.profitcalculationbackend.profit.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProfitCalculationRequest(
        @NotBlank(message = "Tracking number is required")
        @Size(max = 50, message = "Tracking number must not exceed 50 characters")
        @Pattern(
                regexp = "^[A-Za-z0-9-]+$",
                message = "Tracking number can only contain letters, numbers and hyphens"
        )
        String trackingNumber,
        @NotNull(message = "Income is required")
        @DecimalMin(value = "0.01", message = "Income must be greater than zero")
        BigDecimal income,

        @NotNull(message = "Cost is required")
        @DecimalMin(value = "0.00", message = "Cost must be zero or greater")
        BigDecimal cost,

        @NotNull(message = "Additional cost is required")
        @DecimalMin(value = "0.00", message = "Additional cost must be zero or greater")
        BigDecimal additionalCost) {
}
