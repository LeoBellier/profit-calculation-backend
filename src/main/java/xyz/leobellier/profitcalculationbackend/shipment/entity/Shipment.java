package xyz.leobellier.profitcalculationbackend.shipment.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="shipments")
public class Shipment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, unique = true, length = 50)
    private String trackingNumber;

    @Column(nullable = false, length = 50)
    private String customerName;
    @Column(nullable = false, length = 150)
    private String origin;
    @Column(nullable = false, length = 150)
    private String destination;
    @Column(nullable = false)
    private LocalDate shipmentDate;
    @Column(nullable = false, length = 3)
    private String currency;
    @Column(nullable = false, length = 30)
    private String status;

    public Shipment() {}

    public Shipment(String trackingNumber, String customerName, String origin, String destination, LocalDate shipmentDate, String currency, String status) {
        this.trackingNumber = trackingNumber;
        this.customerName = customerName;
        this.origin = origin;
        this.destination = destination;
        this.shipmentDate = shipmentDate;
        this.currency = currency;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getShipmentDate() {
        return shipmentDate;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }
}
