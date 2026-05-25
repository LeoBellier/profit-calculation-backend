package xyz.leobellier.profitcalculationbackend.income.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "income_types")
public class IncomeType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    public IncomeType() {
    }
    public IncomeType(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}
