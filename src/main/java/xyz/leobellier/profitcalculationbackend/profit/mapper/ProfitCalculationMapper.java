package xyz.leobellier.profitcalculationbackend.profit.mapper;

import org.springframework.stereotype.Component;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;
import xyz.leobellier.profitcalculationbackend.profit.entity.ShipmentProfitCalculation;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;

@Component
public class ProfitCalculationMapper {
    public ProfitCalculationResponse toResponse(ShipmentProfitCalculation calculation) {
        Shipment shipment = calculation.getShipment();
        return new ProfitCalculationResponse(
                calculation.getId(),
                shipment.getCustomerName(),
                shipment.getCustomerName(),
                calculation.getTotalIncome(),
                calculation.getTotalCost(),
                calculation.getProfitOrLoss(),
                calculation.getResultType(),
                shipment.getCurrency(),
                calculation.getCalculatedAt()
        );
    }
}
