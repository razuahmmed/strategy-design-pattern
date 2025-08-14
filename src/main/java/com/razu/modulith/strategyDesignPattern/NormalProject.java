package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NormalProject implements Projectable {
    @Override
    public void projection() {
        System.out.println("Normal Projection");
    }
}