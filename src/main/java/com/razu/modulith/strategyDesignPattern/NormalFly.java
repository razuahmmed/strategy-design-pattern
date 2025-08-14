package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NormalFly implements Flyable {
    @Override
    public void fly() {
        System.out.println("Normal Fly");
    }
}