package xyz.leobellier.profitcalculationbackend.profit.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import xyz.leobellier.profitcalculationbackend.cost.entity.CostType;
import xyz.leobellier.profitcalculationbackend.cost.repository.CostTypeRepository;
import xyz.leobellier.profitcalculationbackend.cost.repository.ShipmentCostRepository;
import xyz.leobellier.profitcalculationbackend.income.entity.IncomeType;
import xyz.leobellier.profitcalculationbackend.income.repository.IncomeTypeRepository;
import xyz.leobellier.profitcalculationbackend.income.repository.ShipmentIncomeRepository;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationRequest;
import xyz.leobellier.profitcalculationbackend.profit.dto.ProfitCalculationResponse;
import xyz.leobellier.profitcalculationbackend.profit.entity.ProfitResultType;
import xyz.leobellier.profitcalculationbackend.profit.entity.ShipmentProfitCalculation;
import xyz.leobellier.profitcalculationbackend.profit.mapper.ProfitCalculationMapper;
import xyz.leobellier.profitcalculationbackend.profit.repository.ShipmentProfitCalculationRepository;
import xyz.leobellier.profitcalculationbackend.shared.exception.ResourceNotFoundException;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;
import xyz.leobellier.profitcalculationbackend.shipment.repository.ShipmentRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfitCalculationServiceImplTest {
    @Mock
    private ShipmentRepository shipmentRepository;

    @Mock
    private IncomeTypeRepository incomeTypeRepository;

    @Mock
    private CostTypeRepository costTypeRepository;

    @Mock
    private ShipmentIncomeRepository shipmentIncomeRepository;

    @Mock
    private ShipmentCostRepository shipmentCostRepository;

    @Mock
    private ShipmentProfitCalculationRepository profitCalculationRepository;

    @Mock
    private ProfitCalculationMapper mapper;

    @InjectMocks
    private ProfitCalculationServiceImpl service;

    @Test
    void shouldCalculateProfitAndStoreCalculation() {
        ProfitCalculationRequest request = new ProfitCalculationRequest(
                "SHP-001",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                BigDecimal.ZERO
        );

        Shipment shipment = mock(Shipment.class);
        IncomeType incomeType = mock(IncomeType.class);
        CostType costType = mock(CostType.class);


        when(shipmentRepository.findByTrackingNumber("SHP-001"))
                .thenReturn(Optional.of(shipment));

        when(incomeTypeRepository.findByName("Customer Freight Payment"))
                .thenReturn(Optional.of(incomeType));

        when(costTypeRepository.findByName("Carrier Cost"))
                .thenReturn(Optional.of(costType));


        when(profitCalculationRepository.save(any(ShipmentProfitCalculation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProfitCalculationResponse expectedResponse = new ProfitCalculationResponse(
                1L,
                "SHP-001",
                "Acme Corporation",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                new BigDecimal("30.50"),
                ProfitResultType.PROFIT,
                "EUR",
                LocalDateTime.now()
        );

        when(mapper.toResponse(any(ShipmentProfitCalculation.class)))
                .thenReturn(expectedResponse);

        ProfitCalculationResponse response = service.calculate(request);

        assertThat(response).isEqualTo(expectedResponse);

        ArgumentCaptor<ShipmentProfitCalculation> calculationCaptor =
                ArgumentCaptor.forClass(ShipmentProfitCalculation.class);

        verify(profitCalculationRepository).save(calculationCaptor.capture());

        ShipmentProfitCalculation savedCalculation = calculationCaptor.getValue();

        assertThat(savedCalculation.getTotalIncome()).isEqualByComparingTo("230.50");
        assertThat(savedCalculation.getTotalCost()).isEqualByComparingTo("200.00");
        assertThat(savedCalculation.getProfitOrLoss()).isEqualByComparingTo("30.50");
        assertThat(savedCalculation.getResultType()).isEqualTo(ProfitResultType.PROFIT);

        verify(shipmentIncomeRepository).save(any());
        verify(shipmentCostRepository).save(any());
        verify(costTypeRepository, never()).findByName("Additional Cost");
    }

    @Test
    void shouldCalculateLossWhenCostsAreGreaterThanIncome() {
        ProfitCalculationRequest request = new ProfitCalculationRequest(
                "SHP-001",
                new BigDecimal("230.50"),
                new BigDecimal("240.00"),
                new BigDecimal("10.00")
        );

        Shipment shipment = mock(Shipment.class);
        IncomeType incomeType = mock(IncomeType.class);
        CostType mainCostType = mock(CostType.class);
        CostType additionalCostType = mock(CostType.class);

        when(shipmentRepository.findByTrackingNumber("SHP-001"))
                .thenReturn(Optional.of(shipment));

        when(incomeTypeRepository.findByName("Customer Freight Payment"))
                .thenReturn(Optional.of(incomeType));

        when(costTypeRepository.findByName("Carrier Cost"))
                .thenReturn(Optional.of(mainCostType));

        when(costTypeRepository.findByName("Additional Cost"))
                .thenReturn(Optional.of(additionalCostType));

        when(profitCalculationRepository.save(any(ShipmentProfitCalculation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        when(mapper.toResponse(any(ShipmentProfitCalculation.class)))
                .thenReturn(new ProfitCalculationResponse(
                        1L,
                        "SHP-001",
                        "Acme Corporation",
                        new BigDecimal("230.50"),
                        new BigDecimal("250.00"),
                        new BigDecimal("-19.50"),
                        ProfitResultType.LOSS,
                        "EUR",
                        LocalDateTime.now()
                ));

        ProfitCalculationResponse response = service.calculate(request);

        assertThat(response.resultType()).isEqualTo(ProfitResultType.LOSS);
        assertThat(response.profitOrLoss()).isEqualByComparingTo("-19.50");

        verify(shipmentCostRepository, times(2)).save(any());
    }

    @Test
    void shouldThrowResourceNotFoundExceptionWhenShipmentDoesNotExist() {
        ProfitCalculationRequest request = new ProfitCalculationRequest(
                "SHP-999",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                BigDecimal.ZERO
        );

        when(shipmentRepository.findByTrackingNumber("SHP-999"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.calculate(request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Shipment not found with tracking number: SHP-999");

        verifyNoInteractions(incomeTypeRepository);
        verifyNoInteractions(costTypeRepository);
        verifyNoInteractions(shipmentIncomeRepository);
        verifyNoInteractions(shipmentCostRepository);
        verifyNoInteractions(profitCalculationRepository);
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowResourceNotFoundExceptionWhenIncomeTypeDoesNotExist() {
        ProfitCalculationRequest request = new ProfitCalculationRequest(
                "SHP-001",
                new BigDecimal("230.50"),
                new BigDecimal("200.00"),
                BigDecimal.ZERO
        );

        Shipment shipment = mock(Shipment.class);

        when(shipmentRepository.findByTrackingNumber("SHP-001"))
                .thenReturn(Optional.of(shipment));

        when(incomeTypeRepository.findByName("Customer Freight Payment"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.calculate(request))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Income type not found: Customer Freight Payment");

        verify(shipmentIncomeRepository, never()).save(any());
        verify(shipmentCostRepository, never()).save(any());
        verify(profitCalculationRepository, never()).save(any());
    }
}