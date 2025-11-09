package com.alektro3000.Simulation.Map;

import com.alektro3000.Simulation.Entity.Entity;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Optional;

public interface Map {

    Optional<List<Point2D>> findWay(Point2D destination, Point2D origin);

    <T extends Entity >List<T> findEntities(Class<T> entityClass);


    Point2D findEntityPosition(Entity entity);

    Optional<Entity> findEntityInPosition(Point2D entity);

    boolean addEntity(Entity entity, Point2D destination);

    boolean moveEntity(Entity entity, Point2D destination);

    boolean removeEntity(Entity entity);

    static List<Point2D> basicMovements() {
        return List.of(new Point2D.Double(1, 0), new Point2D.Double(0, 1), new Point2D.Double(-1, 0), new Point2D.Double(0, -1));
    }
}
