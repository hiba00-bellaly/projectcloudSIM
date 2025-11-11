package org.example.simulation.metrics;



import java.util.Random;

public class InteroperabilityModel {
    private final Random random = new Random();

    public double getCommunicationSuccess(double latencyMs, double packetLossProb) {
        double reliability = Math.exp(-0.001 * latencyMs) * (1 - packetLossProb);
        return Math.max(0, Math.min(1, reliability - random.nextDouble() * 0.05));
    }
}

