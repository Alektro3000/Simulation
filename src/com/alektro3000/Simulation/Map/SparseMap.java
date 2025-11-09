package com.alektro3000.Simulation.Map;

import com.alektro3000.Simulation.Entity.Entity;
import com.alektro3000.Simulation.PointUtils.PointUtils;

import java.awt.geom.Point2D;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SparseMap implements Map {
    private final java.util.Map<Point2D, Entity> entities = new HashMap<>();
    private final java.util.Map<Entity, Point2D> positions = new HashMap<>();

    @Override
    public Optional<List<Point2D>> findWay(Point2D destination, Point2D origin) {
        java.util.Map<Point2D, Point2D> movements = new HashMap<>();

        PriorityQueue<Point2D> queue = new PriorityQueue<>(
                Comparator.comparingDouble((Point2D x) -> x.distance(destination)));

        queue.add(origin);
        while (!queue.isEmpty()) {
            Point2D current = queue.poll();

            if (current.equals(destination)) {
                var points = new ArrayList<Point2D>();
                while (current != origin) {
                    points.add(current);
                    current = movements.get(current);
                }
                return Optional.of(points.reversed());
            }

            Point2D finalCurrent = current;
            queue.addAll(Map.basicMovements().stream()
                    .map(x -> PointUtils.add(x, finalCurrent))
                    .filter(x -> !entities.containsKey(x) || x.equals(destination)) //Filter not accessible points
                    .filter(y -> !movements.containsKey(y)) //Filter visited Nodes
                    .peek(x -> movements.put(x, finalCurrent)) //Save movements to restore path
                    .toList());


        }
        return Optional.empty();
    }

    @Override
    public <T extends Entity> List<T> findEntities(Class<T> entityClass) {
        return entities.values().stream()
                .filter(entry -> entityClass.isAssignableFrom(entry.getClass()))
                .map(castEntry -> (T)castEntry)
                .collect(Collectors.toList());
    }

    @Override
    public boolean removeEntity(Entity entity)
    {
        if(!positions.containsKey(entity))
            return false;
        var position = positions.get(entity);
        entities.remove(position);
        positions.remove(entity);
        return true;
    }

    @Override
    public boolean moveEntity(Entity entity, Point2D destination)
    {
        if (entities.containsKey(destination))
            return false;
        var position = positions.get(entity);
        entities.remove(position);
        entities.put(destination, entity);
        positions.put(entity, destination);
        return true;
    }
    @Override
    public Point2D findEntityPosition(Entity entity)
    {
        return positions.get(entity);
    }

    @Override
    public Optional<Entity> findEntityInPosition(Point2D entity) {
        return Optional.ofNullable(entities.get(entity));
    }

    @Override
    public boolean addEntity(Entity entity, Point2D destination) {
        if (entities.containsKey(destination))
            return false;
        entities.put(destination, entity);
        positions.put(entity, destination);
        return true;
    }
}
