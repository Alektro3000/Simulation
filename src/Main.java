import com.alektro3000.Simulation.Action.InitEntities;
import com.alektro3000.Simulation.Action.MoveEntities;
import com.alektro3000.Simulation.Controller.AddEntity;
import com.alektro3000.Simulation.Controller.Command;
import com.alektro3000.Simulation.Controller.Controller;
import com.alektro3000.Simulation.Controller.Help;
import com.alektro3000.Simulation.Entity.Grass;
import com.alektro3000.Simulation.Entity.Herbivore;
import com.alektro3000.Simulation.Entity.Obstacle;
import com.alektro3000.Simulation.Entity.Predator;
import com.alektro3000.Simulation.Injector.Inject;
import com.alektro3000.Simulation.Injector.Injector;
import com.alektro3000.Simulation.Map.EntityWithPosition;
import com.alektro3000.Simulation.Map.Map;
import com.alektro3000.Simulation.Map.SparseMap;
import com.alektro3000.Simulation.Renderer.ConsoleRenderer;
import com.alektro3000.Simulation.Renderer.Renderer;
import com.alektro3000.Simulation.Simulation.Simulation;

import java.awt.geom.Point2D;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, IllegalAccessException, InvocationTargetException, NoSuchMethodException, InstantiationException {

        var inj = Injector.instance();
        inj.registerInjection(Map.class, new SparseMap());
        inj.registerInjection(Renderer.class, new ConsoleRenderer());
        inj.registerInjection(Command.class, new Help());
        var controller = inj.buildObject(Controller.class);
        controller.commands.put("add", new AddEntity());

        inj.registerInjection(Controller.class, controller);


        inj.registerInjection(Map.class, new SparseMap());
        Simulation sim = new Simulation(
                null,
                null,
                null,
                new MoveEntities(),
                new InitEntities(
                        List.of(
                                new EntityWithPosition(inj.buildObject(Grass.class), new Point2D.Double(1, 2)),
                                new EntityWithPosition(inj.buildObject(Grass.class), new Point2D.Double(2, 2)),
                                new EntityWithPosition(inj.buildObject(Grass.class), new Point2D.Double(3, 2)),

                                new EntityWithPosition(inj.buildObject(Obstacle.class), new Point2D.Double(5, 6)),
                                new EntityWithPosition(inj.buildObject(Obstacle.class), new Point2D.Double(3, 6)),
                                new EntityWithPosition(inj.buildObject(Obstacle.class), new Point2D.Double(4, 5)),
                                new EntityWithPosition(inj.buildObject(Obstacle.class), new Point2D.Double(4, 4)),
                                new EntityWithPosition(inj.buildObject(Obstacle.class), new Point2D.Double(4, 3)),

                                new EntityWithPosition(inj.buildObject(Predator.class), new Point2D.Double(9, 1)),

                                new EntityWithPosition(inj.buildObject(Herbivore.class), new Point2D.Double(4, 6))
                        )
                )
                );
        Injector.instance().initObject(sim).Init();
        while(true) {
            sim.nextTurn();
        }
    }
}