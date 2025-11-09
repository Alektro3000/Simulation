package com.alektro3000.Simulation.Entity;

import com.alektro3000.Simulation.Injector.Inject;
import com.alektro3000.Simulation.Map.Map;

import java.awt.geom.Point2D;
import java.util.List;

import static java.lang.Math.min;

abstract public class Creature implements Entity {
    @Inject
    Map map;

    abstract public void makeMove();

    abstract public int getSpeed();

    abstract public void takeDamage(int Damage);

    abstract public int getHp();

    int moveAlongPath(List<Point2D> path, int limit, int start)
    {
        var maxProgress = min(start+limit, path.size());

        for(int i = start; i < maxProgress; i++)
        {
            if(!map.moveEntity(this,path.get(i)))
            {
                return i;
            }
        }
        return maxProgress - start;
    }
}
