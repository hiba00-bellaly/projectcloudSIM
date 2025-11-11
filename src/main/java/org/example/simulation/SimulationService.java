package org.example.simulation;


import org.cloudbus.cloudsim.cloudlets.Cloudlet;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.brokers.DatacenterBrokerSimple;
import org.example.model.SimulationResult;
import org.example.repository.SimulationResultRepository;
import org.example.simulation.environment.CloudEnvironment;
import org.example.simulation.environment.GatewayDevice;
import org.example.simulation.environment.NetworkLink;
import org.example.simulation.environment.SensorDevice;
import org.example.simulation.metrics.AccuracyModel;
import org.example.simulation.metrics.InteroperabilityModel;
import org.example.simulation.metrics.PowerConsumptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class SimulationService {

    private final SimulationResultRepository repository;

    @Autowired
    public SimulationService(SimulationResultRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> runSimulation() {
        CloudSim sim = new CloudSim();
        CloudEnvironment env = new CloudEnvironment(sim);
        GatewayDevice gateway = new GatewayDevice(1000, 1024, 1000, 5000);
        DatacenterBrokerSimple broker = new DatacenterBrokerSimple(sim);
        broker.submitVmList(List.of(gateway));

        // Create sensors
        SensorDevice heartSensor = new SensorDevice("HeartRate", 500, 1000);
        SensorDevice fallSensor = new SensorDevice("FallDetection", 1500, 2000);
        SensorDevice gpsSensor = new SensorDevice("Location", 800, 1500);

        List<Cloudlet> cloudlets = List.of(
                heartSensor.generateCloudlet(),
                fallSensor.generateCloudlet(),
                gpsSensor.generateCloudlet()
        );

        broker.submitCloudletList(cloudlets);

        sim.start();

        // Metrics
        PowerConsumptionModel power = new PowerConsumptionModel(gateway, env.getDatacenter());
        AccuracyModel acc = new AccuracyModel();
        InteroperabilityModel inter = new InteroperabilityModel();

        List<Cloudlet> finished = broker.getCloudletFinishedList();

        long total = cloudlets.size();
        long finishedCount = finished.size();

        double avgExecutionTime = finished.stream()
                .mapToDouble(Cloudlet::getActualCpuTime)
                .average().orElse(0.0);

        double powerUsage = power.getTotalPowerUsage();
        double accuracy = acc.computeAccuracy(0.8, 0.3);
        double interoperability = inter.getCommunicationSuccess(100, 0.01);

        double successRate = total == 0 ? 0.0 : (double) finishedCount / total;

        SimulationResult entity = new SimulationResult(powerUsage, accuracy, interoperability);
        repository.save(entity);

        Map<String, Object> result = new HashMap<>();
        result.put("power", powerUsage);
        result.put("accuracy", accuracy);
        result.put("interoperability", interoperability);
        result.put("cloudletsProcessed", finishedCount);
        result.put("successRate", successRate);
        result.put("avgExecutionTime", avgExecutionTime);
        result.put("totalCloudlets", total);

        return result;
    }
}
