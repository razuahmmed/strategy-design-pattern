package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NormalWalk implements Walkable {
    @Override
    public void walk() {
        System.out.println("Normal Walk");
    }
}