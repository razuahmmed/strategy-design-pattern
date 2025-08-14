package com.razu.modulith.strategyDesignPattern;

/**
 * @author razu ahmmed
 */

public class MainRobot {
    public static void main(String[] args) {
        // Robot cRobot = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly(), new NoProject());
        Robot cRobot = new Robot(new NormalWalk(), new NormalTalk(), new NoFly(), new NoProject());
        cRobot.walk();
        cRobot.talk();
        cRobot.fly();
        cRobot.project();

        System.out.println("=====================================");

        // Robot wRobot = new WorkerRobot(new NoWalk(), new NoTalk(), new NormalFly(), new NormalProject());
        Robot wRobot = new Robot(new NoWalk(), new NoTalk(), new NormalFly(), new NormalProject());
        wRobot.walk();
        wRobot.talk();
        wRobot.fly();
        wRobot.project();
    }
}