package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class CompanionRobot extends Robot {
    public CompanionRobot(Walkable walkable, Talkable talkable, Flyable flyable, Projectable projectable) {
        super(walkable, talkable, flyable, projectable);
    }

    /* @Override
    void projection() {
        System.out.println("Companion Robot");
    } */
}