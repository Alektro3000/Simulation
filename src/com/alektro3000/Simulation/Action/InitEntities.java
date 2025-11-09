package com.alektro3000.Simulation.Action;

import com.alektro3000.Simulation.Entity.Creature;
import com.alektro3000.Simulation.Entity.Entity;
import com.alektro3000.Simulation.Injector.Inject;
import com.alektro3000.Simulation.Map.EntityWithPosition;
import com.alektro3000.Simulation.Map.Map;

import java.util.List;

public class InitEntities implements Action {
    boolean fired = false;
    List<EntityWithPosition>  entities;
    public InitEntities(List<EntityWithPosition> initEntities) {
        entities = initEntities;
    }
    public boolean shouldBeApplied(ActionTime time)
    {
        return time == ActionTime.Init || time == ActionTime.PreMove;
    }
    public void apply(Map map) {
        entities.forEach(e ->
                map.addEntity(e.entity(),e.position()));
        fired =  true;
    }

    @Override
    public boolean expired() {
        return fired;
    }
}
