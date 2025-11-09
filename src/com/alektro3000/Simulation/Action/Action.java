package com.alektro3000.Simulation.Action;

import com.alektro3000.Simulation.Map.Map;

public interface Action {
    void apply(Map map);
    boolean expired();
    boolean shouldBeApplied(ActionTime time);
}
