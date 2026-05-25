package xyz.leobellier.profitcalculationbackend.profit.service;

import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xyz.leobellier.profitcalculationbackend.cost.entity.CostType;
import xyz.leobellier.profitcalculationbackend.cost.entity.ShipmentCost;
import xyz.leobellier.profitcalculationbackend.cost.repository.CostTypeRepository;
import xyz.leobellier.profitcalculationbackend.cost.repository.ShipmentCostRepository;
import xyz.leobellier.profitcalculationbackend.income.entity.IncomeType;
import xyz.leobellier.profitcalculationbackend.income.entity.ShipmentIncome;
import xyz.leobellier.profitcalculationbackend.income.repository.IncomeTypeRepository;
import xyz.leobellier.profitcalculationbackend.income.repository.ShipmentIncomeRepository;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationRequest;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;
import xyz.leobellier.profitcalculationbackend.profit.entity.ProfitResultType;
import xyz.leobellier.profitcalculationbackend.profit.entity.ShipmentProfitCalculation;
import xyz.leobellier.profitcalculationbackend.profit.mapper.ProfitCalculationMapper;
import xyz.leobellier.profitcalculationbackend.profit.repository.ShipmentProfitCalculationRepository;
import xyz.leobellier.profitcalculationbackend.shared.exception.InvalidCalculationDataException;
import xyz.leobellier.profitcalculationbackend.shared.exception.ResourceNotFoundException;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;
import xyz.leobellier.profitcalculationbackend.shipment.repository.ShipmentRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ProfitCalculationServiceImpl implements ProfitCalculationService {

    private static final String DEFAULT_INCOME_TYPE = "Customer Freight Payment";
    private static final String DEFAULT_COST_TYPE = "Carrier Cost";
    private static final String ADDITIONAL_COST_TYPE = "Additional Cost";

    private final ShipmentRepository shipmentRepository;
    private final IncomeTypeRepository incomeTypeRepository;
    private final CostTypeRepository costTypeRepository;
    private final ShipmentIncomeRepository shipmentIncomeRepository;
    private final ShipmentCostRepository shipmentCostRepository;
    private final ShipmentProfitCalculationRepository profitCalculationRepository;
    private final ProfitCalculationMapper mapper;

    public ProfitCalculationServiceImpl(
            ShipmentRepository shipmentRepository,
            IncomeTypeRepository incomeTypeRepository,
            CostTypeRepository costTypeRepository,
            ShipmentIncomeRepository shipmentIncomeRepository,
            ShipmentCostRepository shipmentCostRepository,
            ShipmentProfitCalculationRepository profitCalculationRepository,
            ProfitCalculationMapper mapper
    ) {
        this.shipmentRepository = shipmentRepository;
        this.incomeTypeRepository = incomeTypeRepository;
        this.costTypeRepository = costTypeRepository;
        this.shipmentIncomeRepository = shipmentIncomeRepository;
        this.shipmentCostRepository = shipmentCostRepository;
        this.profitCalculationRepository = profitCalculationRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public ProfitCalculationResponse calculate(ProfitCalculationRequest request) {
        Shipment shipment = findShipmentByTrackingNumber(request.trackingNumber());

        saveIncome(shipment, request.income());
        saveMainCost(shipment, request.cost());
        saveAdditionalCostIfNeeded(shipment, request.additionalCost());

        BigDecimal totalIncome = request.income();
        BigDecimal totalCost = request.cost().add(request.additionalCost());
        BigDecimal profitOrLoss = totalIncome.subtract(totalCost);

        ProfitResultType resultType = resolveResultType(profitOrLoss);

        ShipmentProfitCalculation calculation = new ShipmentProfitCalculation(
                shipment,
                totalIncome,
                totalCost,
                profitOrLoss,
                resultType,
                LocalDateTime.now()
        );

        ShipmentProfitCalculation savedCalculation =
                profitCalculationRepository.save(calculation);

        return mapper.toResponse(savedCalculation);
    }
    private Shipment findShipmentByTrackingNumber(String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with tracking number: " + trackingNumber
                ));
    }

    private void saveIncome(Shipment shipment, BigDecimal amount) {
        IncomeType incomeType = incomeTypeRepository.findByName(DEFAULT_INCOME_TYPE)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Income type not found: " + DEFAULT_INCOME_TYPE
                ));

        ShipmentIncome income = new ShipmentIncome(
                shipment,
                incomeType,
                "Customer income entered from profit calculation form",
                amount,
                LocalDate.now()
        );

        shipmentIncomeRepository.save(income);
    }

    private void saveMainCost(Shipment shipment, BigDecimal amount) {
        CostType costType = costTypeRepository.findByName(DEFAULT_COST_TYPE)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cost type not found: " + DEFAULT_COST_TYPE
                ));

        ShipmentCost cost = new ShipmentCost(
                shipment,
                costType,
                "Main service cost entered from profit calculation form",
                amount,
                LocalDate.now()
        );

        shipmentCostRepository.save(cost);
    }

    private void saveAdditionalCostIfNeeded(Shipment shipment, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }

        CostType costType = costTypeRepository.findByName(ADDITIONAL_COST_TYPE)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cost type not found: " + ADDITIONAL_COST_TYPE
                ));

        ShipmentCost additionalCost = new ShipmentCost(
                shipment,
                costType,
                "Additional cost entered from profit calculation form",
                amount,
                LocalDate.now()
        );

        shipmentCostRepository.save(additionalCost);
    }

    private ProfitResultType resolveResultType(BigDecimal profitOrLoss) {
        int sign = profitOrLoss.signum();

        if (sign > 0) {
            return ProfitResultType.PROFIT;
        }

        if (sign < 0) {
            return ProfitResultType.LOSS;
        }

        return ProfitResultType.BREAK_EVEN;
    }
}