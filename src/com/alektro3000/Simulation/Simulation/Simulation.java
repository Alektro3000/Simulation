package com.alektro3000.Simulation.Simulation;

import com.alektro3000.Simulation.Action.Action;
import com.alektro3000.Simulation.Action.ActionTime;
import com.alektro3000.Simulation.Controller.Controller;
import com.alektro3000.Simulation.Injector.Inject;
import com.alektro3000.Simulation.Map.Map;
import com.alektro3000.Simulation.Map.SparseMap;
import com.alektro3000.Simulation.Renderer.ConsoleRenderer;
import com.alektro3000.Simulation.Renderer.Renderer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Simulation {

    @Inject
    private final Map map;

    @Inject
    private final Renderer renderer;

    private final List<Action> actions;

    @Inject

    private final Controller controller;

    public Simulation(Map map, Renderer renderer, Controller controller, Action... actions) {
        this(map, renderer, controller, new ArrayList<>(List.of(actions)));
    }
    public Simulation(Map map, Renderer renderer, Controller controller, List<Action> actions) {
        this.map = map;
        this.renderer = renderer;
        this.actions = actions;
        this.controller = controller;
    }

    public void Init()
    {
        applyActions(ActionTime.Init);
        renderer.draw(map);
    }

    public void nextTurn()
    {
        controller.alterActions(actions);
        applyActions(ActionTime.PreMove);
        applyActions(ActionTime.Move);
        applyActions(ActionTime.PreRenderer);
        renderer.draw(map);
        applyActions(ActionTime.PostRenderer);
    }
    void applyActions(ActionTime actionTime)
    {
        actions.removeIf(Action::expired);

        actions.stream()
                .filter(action -> action.shouldBeApplied(actionTime))
                .forEach(action -> action.apply(map));
    }

}
