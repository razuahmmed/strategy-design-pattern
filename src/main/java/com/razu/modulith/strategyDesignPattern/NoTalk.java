package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NoTalk implements Talkable {
    @Override
    public void talk() {
        System.out.println("No Talk");
    }
}