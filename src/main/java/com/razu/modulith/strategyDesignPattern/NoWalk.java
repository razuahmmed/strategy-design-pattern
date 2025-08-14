package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NoWalk implements Walkable {
    @Override
    public void walk() {
        System.out.println("No Walk");
    }
}