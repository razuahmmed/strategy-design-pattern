package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NoFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("No Fly");
    }
}