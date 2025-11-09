package com.alektro3000.Simulation.Controller;

import com.alektro3000.Simulation.Action.Action;
import com.alektro3000.Simulation.Injector.Inject;

import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Controller {

    public final HashMap<String, Command> commands = new HashMap<>();
    @Inject
    Command defaultCommand;
    Scanner scanner = new Scanner(System.in);

    public void alterActions(List<Action> actions) {
        System.out.println("Enter command to alter map:");
        System.out.print("> ");
        do{

            var commandId = scanner.nextLine();
            if ("exit".equals(commandId)) {
                return;
            }
            if (commands.containsKey(commandId)) {
                commands.get(commandId).invoke(actions, commandId, this);
            } else {
                defaultCommand.invoke(actions, commandId, this);
            }
            System.out.print("> ");
        } while (true);

    }
}
