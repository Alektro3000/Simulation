package com.alektro3000.Simulation.Action;

import com.alektro3000.Simulation.Entity.Creature;
import com.alektro3000.Simulation.Entity.Entity;
import com.alektro3000.Simulation.Map.Map;

public class MoveEntities implements Action {
    @Override
    public boolean shouldBeApplied(ActionTime time)
    {
        return time == ActionTime.Move;
    }

    @Override
    public void apply(Map map) {
        map.findEntities(Creature.class).forEach(Creature::makeMove);
    }

    @Override
    public boolean expired() {
        return false;
    }

}
