package org.example.simulation;

public class SimulationParameters {
    private int numHeartSensors = 1;
    private int numFallSensors = 1;
    private int numLocationSensors = 1;
    private int simulationDurationSeconds = 600;
    private int heartRateFreqSeconds = 5;
    private int fallAggregateMs = 200;
    private int locationFreqSeconds = 20;
    private boolean gatewayPreprocessingEnabled = true;
    private double preprocessingReductionFactor = 0.6;

    // getters & setters
    public int getNumHeartSensors() { return numHeartSensors; }
    public void setNumHeartSensors(int numHeartSensors) { this.numHeartSensors = numHeartSensors; }
    public int getNumFallSensors() { return numFallSensors; }
    public void setNumFallSensors(int numFallSensors) { this.numFallSensors = numFallSensors; }
    public int getNumLocationSensors() { return numLocationSensors; }
    public void setNumLocationSensors(int numLocationSensors) { this.numLocationSensors = numLocationSensors; }
    public int getSimulationDurationSeconds() { return simulationDurationSeconds; }
    public void setSimulationDurationSeconds(int simulationDurationSeconds) { this.simulationDurationSeconds = simulationDurationSeconds; }
    public int getHeartRateFreqSeconds() { return heartRateFreqSeconds; }
    public void setHeartRateFreqSeconds(int heartRateFreqSeconds) { this.heartRateFreqSeconds = heartRateFreqSeconds; }
    public int getFallAggregateMs() { return fallAggregateMs; }
    public void setFallAggregateMs(int fallAggregateMs) { this.fallAggregateMs = fallAggregateMs; }
    public int getLocationFreqSeconds() { return locationFreqSeconds; }
    public void setLocationFreqSeconds(int locationFreqSeconds) { this.locationFreqSeconds = locationFreqSeconds; }
    public boolean isGatewayPreprocessingEnabled() { return gatewayPreprocessingEnabled; }
    public void setGatewayPreprocessingEnabled(boolean gatewayPreprocessingEnabled) { this.gatewayPreprocessingEnabled = gatewayPreprocessingEnabled; }
    public double getPreprocessingReductionFactor() { return preprocessingReductionFactor; }
    public void setPreprocessingReductionFactor(double preprocessingReductionFactor) { this.preprocessingReductionFactor = preprocessingReductionFactor; }
}
