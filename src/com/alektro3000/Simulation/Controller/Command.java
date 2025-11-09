package com.alektro3000.Simulation.Controller;

import com.alektro3000.Simulation.Action.Action;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Scanner;

public interface Command {
    void invoke(List<Action> actions, String calledName, Controller controller);

    static Point2D.Double parsePoint(String input) {

        input = input.replaceAll("[^0-9.,-]", "");
        String[] parts = input.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid point format: " + input);
        }

        double x = Double.parseDouble(parts[0]);
        double y = Double.parseDouble(parts[1]);

        return new Point2D.Double(x, y);
    }
    Scanner scanner = new Scanner(System.in);
}
