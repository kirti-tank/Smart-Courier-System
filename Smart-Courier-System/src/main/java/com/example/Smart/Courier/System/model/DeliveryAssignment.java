package com.example.Smart.Courier.System.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class DeliveryAssignment {
    @Id
    @GeneratedValue
    private Long id;

    @NotNull(message = "Agent is required")
    @ManyToOne
    private User agent;

    @NotNull(message = "Package is required")
    @ManyToOne
    @JoinColumn(name = "package_id")
    private Packages packages;

    private LocalDateTime assignedTime;

    @NotBlank(message = "Status is required")
    private String status;

    private LocalDateTime updatedTime;

    public DeliveryAssignment() {}


    public DeliveryAssignment(User agent, Packages packages, LocalDateTime assignedTime, String status, LocalDateTime updatedTime) {
        this.agent = agent;
        this.packages = packages;
        this.assignedTime = assignedTime;
        this.status = status;
        this.updatedTime = updatedTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getAgent() {
        return agent;
    }

    public void setAgent(User agent) {
        this.agent = agent;
    }

    public Packages getPackages() {
        return packages;
    }

    public void setPackages(Packages packages) {
        this.packages = packages;
    }

    public LocalDateTime getAssignedTime() {
        return assignedTime;
    }

    public void setAssignedTime(LocalDateTime assignedTime) {
        this.assignedTime = assignedTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(LocalDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DeliveryAssignment that = (DeliveryAssignment) o;
        return Objects.equals(id, that.id) && Objects.equals(agent, that.agent) && Objects.equals(packages, that.packages) && Objects.equals(assignedTime, that.assignedTime) && Objects.equals(status, that.status) && Objects.equals(updatedTime, that.updatedTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, agent, packages, assignedTime, status, updatedTime);
    }

}
