package com.alektro3000.Simulation.Renderer;

import com.alektro3000.Simulation.Map.Map;

import java.awt.geom.Point2D;

public class ConsoleRenderer implements Renderer {

    @Override
    public void draw(Map map) {
        for(int i = 0; i < 10; i++)
        {
            for(int j = 0; j < 10; j++)
            {
                var entity = map.findEntityInPosition(new Point2D.Double(i,j));
                if(entity.isPresent())
                {
                    System.out.print(entity.get().getClass().getSimpleName().charAt(0));
                }
                else
                {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
