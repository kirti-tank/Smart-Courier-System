package com.example.Smart.Courier.System.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Objects;

@Entity
public class Packages {
    @Id
    @GeneratedValue
    private Long id;

    @NotNull(message = "Order is required")
    @ManyToOne
    private Order order;

    @NotBlank(message = "Source location is required")
    private String sourceLocation;

    @NotBlank(message = "Destination location is required")
    private String destinationLocation;

    @Positive(message = "Weight must be positive")
    private double weight;

    @NotBlank(message = "Status is required")
    private String status;

    public Packages() {}

    public Packages(Order order, String sourceLocation, String destinationLocation, double weight, String status) {
        this.order = order;
        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.weight = weight;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getSourceLocation() {
        return sourceLocation;
    }

    public void setSourceLocation(String sourceLocation) {
        this.sourceLocation = sourceLocation;
    }

    public String getDestinationLocation() {
        return destinationLocation;
    }

    public void setDestinationLocation(String destinationLocation) {
        this.destinationLocation = destinationLocation;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Packages packages = (Packages) o;
        return Double.compare(weight, packages.weight) == 0 && Objects.equals(id, packages.id) && Objects.equals(order, packages.order) && Objects.equals(sourceLocation, packages.sourceLocation) && Objects.equals(destinationLocation, packages.destinationLocation) && Objects.equals(status, packages.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, order, sourceLocation, destinationLocation, weight, status);
    }
}
