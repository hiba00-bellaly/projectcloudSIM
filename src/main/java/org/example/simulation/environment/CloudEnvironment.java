package org.example.simulation.environment;



import org.cloudbus.cloudsim.allocationpolicies.VmAllocationPolicySimple;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.datacenters.Datacenter;
import org.cloudbus.cloudsim.datacenters.DatacenterSimple;
import org.cloudbus.cloudsim.hosts.Host;
import org.cloudbus.cloudsim.hosts.HostSimple;

import org.cloudbus.cloudsim.power.models.PowerModelHostSimple;
import org.cloudbus.cloudsim.resources.Pe;
import org.cloudbus.cloudsim.resources.PeSimple;

import java.util.ArrayList;
import java.util.List;

public class CloudEnvironment {

    private final CloudSim simulation;
    private final Datacenter datacenter;

    public CloudEnvironment(CloudSim simulation) {
        this.simulation = simulation;
        this.datacenter = createDatacenter();
    }

    private Datacenter createDatacenter() {
        // Create a list of Processing Elements (PEs) = CPU cores
        List<Pe> peList = new ArrayList<>();
        int mips = 2000; // millions of instructions per second per PE
        int numberOfPes = 4; // host with 4 cores

        for (int i = 0; i < numberOfPes; i++) {
            peList.add(new PeSimple(mips)); // add one PE
        }

        // Host specifications
        long ram = 16384;   // MB
        long bw = 10000;    // Mbps
        long storage = 1_000_000; // MB

        Host host = new HostSimple(ram, bw, storage, peList);
        host.setPowerModel(new PowerModelHostSimple(100, 10)); // Max 100W, idle 10W

        List<Host> hostList = new ArrayList<>();
        hostList.add(host);

        // Create the datacenter with a simple VM allocation policy
        Datacenter datacenter = new DatacenterSimple(simulation, hostList, new VmAllocationPolicySimple());
        datacenter.getCharacteristics().setCostPerSecond(0.1);
        datacenter.getCharacteristics().setCostPerMem(0.05);
        datacenter.getCharacteristics().setCostPerStorage(0.001);
        datacenter.getCharacteristics().setCostPerBw(0.0);

        return datacenter;
    }

    public Datacenter getDatacenter() {
        return datacenter;
    }
}
