package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class NormalTalk implements Talkable {
    @Override
    public void talk() {
        System.out.println("Normal Talk");
    }
}