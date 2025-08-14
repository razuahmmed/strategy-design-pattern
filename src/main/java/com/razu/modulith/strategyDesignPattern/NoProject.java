package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NoProject implements Projectable {
    @Override
    public void projection() {
        System.out.println("No Projection");
    }
}