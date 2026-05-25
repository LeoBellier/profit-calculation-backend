package xyz.leobellier.profitcalculationbackend.cost.entity;

import jakarta.persistence.*;
import xyz.leobellier.profitcalculationbackend.shipment.entity.Shipment;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "shipment_costs")
public class ShipmentCost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cost_type_id", nullable = false)
    private CostType costType;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, precision = 12, scale = 2, name = "amount")
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate costDate;

    protected ShipmentCost() {
    }

    public ShipmentCost(Shipment shipment, CostType costType, String description, BigDecimal amount, LocalDate costDate) {
        this.shipment = shipment;
        this.costType = costType;
        this.description = description;
        this.amount = amount;
        this.costDate = costDate;
    }

    public Long getId() {
        return id;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public CostType getCostType() {
        return costType;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getCostDate() {
        return costDate;
    }
}
