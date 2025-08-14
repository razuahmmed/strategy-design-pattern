package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class Robot {

    private Walkable walkable;
    private Talkable talkable;
    private Flyable flyable;
    private Projectable projectable;

    public Robot(Walkable walkable, Talkable talkable, Flyable flyable, Projectable projectable) {
        this.walkable = walkable;
        this.talkable = talkable;
        this.flyable = flyable;
        this.projectable = projectable;
    }

    public void walk() {
        walkable.walk();
    }

    public void talk() {
        talkable.talk();
    }

    public void fly() {
        flyable.fly();
    }

    public void project() {
        projectable.projection();
    }

    // abstract void projection();
}