package xyz.leobellier.profitcalculationbackend.income.entity;

import jakarta.persistence.*;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "shipment_incomes")
public class ShipmentIncome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "income_type_id", nullable = false)
    private IncomeType incomeType;
    @Column(length = 255)
    private String description;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;
    @Column
    private LocalDate incomeDate;

    public ShipmentIncome() {
    }

    public ShipmentIncome(Shipment shipment, IncomeType incomeType, String description, BigDecimal amount, LocalDate incomeDate) {
        this.shipment = shipment;
        this.incomeType = incomeType;
        this.description = description;
        this.amount = amount;
        this.incomeDate = incomeDate;
    }

    public long getId() {
        return id;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public IncomeType getIncomeType() {
        return incomeType;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getIncomeDate() {
        return incomeDate;
    }
}
