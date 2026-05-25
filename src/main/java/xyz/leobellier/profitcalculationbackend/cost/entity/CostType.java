package xyz.leobellier.profitcalculationbackend.cost.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cost_types")
public class CostType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    public CostType(String name) {
        this.name = name;
    }
    protected CostType() {}

    public Long getId() {
        return id;
    }
    public String getName() {
        return this.name;
    }
}
