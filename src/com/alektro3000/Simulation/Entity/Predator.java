package com.alektro3000.Simulation.Entity;

import java.util.Comparator;
import java.util.Optional;

public class Predator extends Creature {

    @Override
    public void makeMove() {
        var loc = map.findEntityPosition(this);
        var targetPath = map.findEntities(Herbivore.class).stream()
                .map(x -> map.findWay(map.findEntityPosition(x), loc))
                .filter(Optional::isPresent)
                .min(Comparator.comparing(x -> x.get().size()));

        targetPath.ifPresent(point2DS -> {
            var moved = moveAlongPath(point2DS.get(), getSpeed(), 0);

            //Try to bite
            if (moved <= getSpeed() - 2 && moved == point2DS.get().size() - 1) {

                var targetLoc = point2DS.get().getLast();
                var target = map.findEntityInPosition(targetLoc);

                target.ifPresent(target2 -> {
                    if (target2 instanceof Creature) {
                        ((Creature) target2).takeDamage(3);
                    }
                });

            }
        });
    }

    @Override
    public int getSpeed() {
        return 2;
    }

    @Override
    public void takeDamage(int Damage) {

    }

    @Override
    public int getHp() {
        return 0;
    }
}
