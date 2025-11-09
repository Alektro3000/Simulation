package com.alektro3000.Simulation.Map;

import com.alektro3000.Simulation.Entity.Entity;

import java.awt.geom.Point2D;

public record EntityWithPosition(Entity entity, Point2D position) {}
