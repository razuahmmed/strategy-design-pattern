package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class WorkerRobot extends Robot {
    public WorkerRobot(Walkable walkable, Talkable talkable, Flyable flyable, Projectable projectable) {
        super(walkable, talkable, flyable, projectable);
    }

    /* @Override
    void projection() {
        System.out.println("Worker Robot");
    } */
}