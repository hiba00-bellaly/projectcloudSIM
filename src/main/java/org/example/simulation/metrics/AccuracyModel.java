package org.example.simulation.metrics;



import java.util.Random;

public class AccuracyModel {
    private final Random random = new Random();

    public double computeAccuracy(double samplingRate, double reductionFactor) {
        // accuracy = base - penalty(sampling) - penalty(reduction)
        double accuracy = 1.0 - (0.002 * (1 / samplingRate)) - (0.2 * reductionFactor);
        return Math.max(0.7, accuracy - random.nextDouble() * 0.05); // clamp min 0.7
    }
}
