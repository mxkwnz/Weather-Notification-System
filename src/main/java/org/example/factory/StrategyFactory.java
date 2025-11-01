package org.example.factory;

import org.example.strategy.ManualStrategy;
import org.example.strategy.RealTimeStrategy;
import org.example.strategy.SimulatedStrategy;
import org.example.strategy.UpdateStrategy;

public class StrategyFactory {
    public UpdateStrategy getUpdateStrategy(String type) {
        if (type.equalsIgnoreCase("Real-TIme")) {
            return new RealTimeStrategy();
        }
        if (type.equalsIgnoreCase("Manual")) {
            return new ManualStrategy();
        }
        if (type.equalsIgnoreCase("Simulated")) {
            return new SimulatedStrategy();
        }
        return null;
    }
}
