package com.alektro3000.Simulation.Entity;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Herbivore extends Creature {
    int health = 2;
    List<Point2D> selectedPath;
    int progress;

    Entity selectedTarget;

    @Override
    public void makeMove() {
        if(health <= 0)
            return;
        if (selectedTarget != null && selectedPath.size() == progress + 1) {
            if (map.removeEntity(selectedTarget)) {
                selectedTarget = null;
                return;
            }
        }
        if (selectedTarget == null) {
            buildPath();
        }
        if (selectedPath.size() > progress + 1) {
            var moved = moveAlongPath(selectedPath, getSpeed(), progress);
            progress += moved;
            while (moved != getSpeed() && selectedPath.size() != progress + 1) {
                buildPath();
                var mov = moveAlongPath(selectedPath, getSpeed() - moved, progress);
                moved += mov;
                progress += mov;
            }
        }

    }

    void buildPath() {
        final var grass = map.findEntities(Grass.class);
        if (grass.isEmpty()) {
            return;
        }
        final var selected = grass.get(ThreadLocalRandom.current().nextInt(grass.size()));

        final var way = map.findWay(map.findEntityPosition(selected), map.findEntityPosition(this));
        way.ifPresent(point2DS -> {
            selectedTarget = selected;
            selectedPath = point2DS;
            progress = 0;
        });
    }

    @Override
    public int getSpeed() {
        return 1;
    }

    @Override
    public void takeDamage(int Damage) {
        health -= Damage;
        if (health <= 0)
            map.removeEntity(this);
    }

    @Override
    public int getHp() {
        return health;
    }
}
