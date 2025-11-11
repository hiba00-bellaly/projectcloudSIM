package org.example.simulation.environment;


import org.cloudbus.cloudsim.vms.VmSimple;

public class GatewayDevice extends VmSimple {
    private double batteryEnergy; // joules
    private double powerPerMips;  // joules per MIPS

    public GatewayDevice(double mips, long ram, long bw, long size) {
        super(mips, 1);
        this.setRam(ram).setBw(bw).setSize(size);
        this.batteryEnergy = 20000; // e.g., 20 kJ battery
        this.powerPerMips = 0.05;   // example consumption
    }

    public void consumeEnergy(double mipsExecuted) {
        batteryEnergy -= (mipsExecuted * powerPerMips);
    }

    public double getRemainingEnergy() {
        return batteryEnergy;
    }
}
