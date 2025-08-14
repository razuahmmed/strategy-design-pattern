package com.razu.modulith.others.p2;

/**
 * @author razu ahmmed
 */

public class Tiger extends Animal {
    public void chase() {
        System.out.println("Tiger is chasing");
    }

    @Override
    public void eat() {
        System.out.println("Tiger is eating");
    }
}