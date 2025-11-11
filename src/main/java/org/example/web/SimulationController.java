package org.example.web;

import org.example.simulation.SimulationService;
import org.example.model.SimulationResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class SimulationController {

    private final SimulationService simulationService;

    public SimulationController(SimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @GetMapping("/run-simulation")
    public Map<String, Object> runSimulation() {
        return simulationService.runSimulation();
    }


}
