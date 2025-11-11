package org.example.simulation.environment;



import java.util.Random;

/**
 * Represents a logical network connection between two devices (e.g. Sensor -> Gateway, Gateway -> Cloud).
 * It simulates latency, bandwidth, and packet loss probability.
 */
public class NetworkLink {

    private final String name;
    private double latencyMs;          // Network latency (milliseconds)
    private double bandwidthMbps;      // Bandwidth (megabits per second)
    private double packetLossRate;     // Probability of packet loss (0.0 - 1.0)
    private final Random random;

    public NetworkLink(String name, double latencyMs, double bandwidthMbps, double packetLossRate) {
        this.name = name;
        this.latencyMs = latencyMs;
        this.bandwidthMbps = bandwidthMbps;
        this.packetLossRate = packetLossRate;
        this.random = new Random();
    }

    /**
     * Calculates transmission time (in milliseconds) for a given payload size (bytes),
     * considering latency and bandwidth.
     */
    public double calculateTransmissionTimeMs(long payloadBytes) {
        // Convert bandwidth Mbps -> bytes/ms = (Mbps * 1_000_000 / 8) / 1000
        double bandwidthBytesPerMs = (bandwidthMbps * 1_000_000.0 / 8.0) / 1000.0;
        double transmissionDelay = payloadBytes / bandwidthBytesPerMs;
        return latencyMs + transmissionDelay;
    }

    /**
     * Simulates whether a packet is successfully delivered (based on packet loss probability).
     */
    public boolean isPacketDelivered() {
        return random.nextDouble() > packetLossRate;
    }

    /**
     * Returns a simulated interoperability reliability score (0–1),
     * based on latency and packet loss.
     * This can be used by the InteroperabilityModel.
     */
    public double getReliabilityScore() {
        double latencyImpact = Math.exp(-0.002 * latencyMs);
        double reliability = latencyImpact * (1 - packetLossRate);
        return Math.max(0, Math.min(1, reliability));
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public double getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(double latencyMs) {
        this.latencyMs = latencyMs;
    }

    public double getBandwidthMbps() {
        return bandwidthMbps;
    }

    public void setBandwidthMbps(double bandwidthMbps) {
        this.bandwidthMbps = bandwidthMbps;
    }

    public double getPacketLossRate() {
        return packetLossRate;
    }

    public void setPacketLossRate(double packetLossRate) {
        this.packetLossRate = packetLossRate;
    }

    @Override
    public String toString() {
        return String.format("NetworkLink[%s] latency=%.1fms, bandwidth=%.1fMbps, loss=%.2f%%",
                name, latencyMs, bandwidthMbps, packetLossRate * 100);
    }
}
