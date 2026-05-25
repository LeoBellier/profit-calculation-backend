package xyz.leobellier.profitcalculationbackend.profit.entity;

import jakarta.persistence.*;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "shipment_profit_calculations")
public class ShipmentProfitCalculation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;

    @Column(name = "total_income", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalIncome;

    @Column(name = "total_cost", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "profit_or_loss", nullable = false, precision = 12, scale = 2)
    private BigDecimal profitOrLoss;

    @Enumerated(EnumType.STRING)
    @Column(name = "result_type", nullable = false, length = 20)
    private ProfitResultType resultType;

    @Column(name = "calculated_at", nullable = false)
    private LocalDateTime calculatedAt;

    protected ShipmentProfitCalculation() {
    }

    public ShipmentProfitCalculation(Shipment shipment, BigDecimal totalIncome, BigDecimal totalCost, BigDecimal profitOrLoss, ProfitResultType resultType, LocalDateTime calculatedAt) {
        this.shipment = shipment;
        this.totalIncome = totalIncome;
        this.totalCost = totalCost;
        this.profitOrLoss = profitOrLoss;
        this.resultType = resultType;
        this.calculatedAt = calculatedAt;
    }

    public Long getId() {
        return id;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public BigDecimal getProfitOrLoss() {
        return profitOrLoss;
    }

    public ProfitResultType getResultType() {
        return resultType;
    }

    public LocalDateTime getCalculatedAt() {
        return calculatedAt;
    }
}
