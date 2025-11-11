package org.example.simulation.metrics;



import org.cloudbus.cloudsim.datacenters.Datacenter;
import org.cloudbus.cloudsim.hosts.Host;
import org.cloudbus.cloudsim.power.models.PowerModelHost;
import org.cloudbus.cloudsim.power.models.PowerModelHostSimple;
import org.example.simulation.environment.GatewayDevice;

/**
 * Computes total energy consumption (Gateway + Cloud Datacenter)
 * in a CloudSim Plus simulation.
 */
public class PowerConsumptionModel {
    private final GatewayDevice gateway;
    private final Datacenter datacenter;

    public PowerConsumptionModel(GatewayDevice gateway, Datacenter datacenter) {
        this.gateway = gateway;
        this.datacenter = datacenter;
    }

    public double getTotalPowerUsage() {
        // Gateway energy used (battery drop)
        double gatewayEnergyUsed = 20000 - gateway.getRemainingEnergy();

        // Cloud host total "potential" energy consumption (approximate)
        double cloudEnergyUsed = 0.0;

        for (Host host : datacenter.getHostList()) {
            PowerModelHost model = host.getPowerModel();
            if (model instanceof PowerModelHostSimple simpleModel) {
                // safe cast — PowerModelHostSimple has getMaxPower() and getStaticPower()
                double maxPower = simpleModel.getMaxPower();
                double staticPower = simpleModel.getStaticPower();
                cloudEnergyUsed += (maxPower + staticPower) / 2.0; // example approximation
            } else {
                // fallback if using another power model implementation
                cloudEnergyUsed += 50.0; // arbitrary placeholder
            }
        }

        return gatewayEnergyUsed + cloudEnergyUsed;
    }
}
