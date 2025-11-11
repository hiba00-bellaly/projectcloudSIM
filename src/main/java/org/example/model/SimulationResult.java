package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SimulationResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double power;
    private double accuracy;
    private double interoperability;
    private LocalDateTime createdAt = LocalDateTime.now();

    public SimulationResult() {}

    public SimulationResult(double power, double accuracy, double interoperability) {
        this.power = power;
        this.accuracy = accuracy;
        this.interoperability = interoperability;
    }

    // Getters and setters
    public Long getId() { return id; }
    public double getPower() { return power; }
    public double getAccuracy() { return accuracy; }
    public double getInteroperability() { return interoperability; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setPower(double power) { this.power = power; }
    public void setAccuracy(double accuracy) { this.accuracy = accuracy; }
    public void setInteroperability(double interoperability) { this.interoperability = interoperability; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
