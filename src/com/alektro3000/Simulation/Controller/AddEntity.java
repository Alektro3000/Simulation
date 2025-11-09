package com.alektro3000.Simulation.Controller;

import com.alektro3000.Simulation.Action.Action;
import com.alektro3000.Simulation.Action.InitEntities;
import com.alektro3000.Simulation.Entity.Entity;
import com.alektro3000.Simulation.Injector.Injector;
import com.alektro3000.Simulation.Map.EntityWithPosition;

import java.awt.geom.Point2D;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddEntity implements Command {

    @Override
    public void invoke(List<Action> actions, String calledName, Controller controller) {
        var Entities = new ArrayList< EntityWithPosition >();
        do {
            System.out.println("Type:");
            var entityName = scanner.nextLine();
            try {
                var entityClass = Class.forName("com.alektro3000.Simulation.Entity." + entityName);
                var entity = Injector.instance().buildObject(entityClass);
                System.out.println("Pos:");
                Entities.add(new EntityWithPosition((Entity) entity, Command.parsePoint(scanner.nextLine())));
            }
            catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvocationTargetException | InstantiationException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Do you wish to add another entity? [y/n]");
        } while(scanner.nextLine().equalsIgnoreCase("y"));


         var action = new InitEntities(Entities);
         actions.add(action);
    }
}
