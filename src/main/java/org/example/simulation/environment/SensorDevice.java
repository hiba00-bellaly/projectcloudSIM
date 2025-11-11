package org.example.simulation.environment;


import org.cloudbus.cloudsim.cloudlets.CloudletSimple;
import org.cloudbus.cloudsim.utilizationmodels.UtilizationModelDynamic;
import java.util.HashMap;
import java.util.Map;

public class SensorDevice {
    private final String sensorType;
    private final long baseLength;
    private final long dataSize;
    private static long cloudletCounter = 0;
    private static final Map<Long, String> cloudletLabels = new HashMap<>();

    public SensorDevice(String sensorType, long baseLength, long dataSize) {
        this.sensorType = sensorType;
        this.baseLength = baseLength;
        this.dataSize = dataSize;
    }

    public CloudletSimple generateCloudlet() {
        var util = new UtilizationModelDynamic(0.5);
        CloudletSimple cloudlet = new CloudletSimple(baseLength, 1);
        cloudlet
                .setFileSize(dataSize)
                .setOutputSize(500)
                .setUtilizationModelCpu(util)
                .setUtilizationModelRam(util)
                .setUtilizationModelBw(util);

        long id = ++cloudletCounter;
        cloudlet.setId(id);
        cloudletLabels.put(id, sensorType + "_Cloudlet");

        return cloudlet;
    }

    public String getLabelForCloudlet(long id) {
        return cloudletLabels.get(id);
    }

    public String getSensorType() {
        return sensorType;
    }
}
