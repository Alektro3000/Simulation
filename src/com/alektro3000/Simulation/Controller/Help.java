package com.alektro3000.Simulation.Controller;

import com.alektro3000.Simulation.Action.Action;

import java.util.List;

public class Help implements Command {

    @Override
    public void invoke(List<Action> actions, String calledName, Controller controller) {
        System.out.println("""
            Commands:
            exit: to end entering commands,
            add: add entity,
            """);

    }
}
