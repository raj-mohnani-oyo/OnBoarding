package com.example.demo;


public class GameRunner {
    MarioGame game;
    public GameRunner(MarioGame marioGame)
    {
        this.game=marioGame;
    }
    public void run()
    {
        System.out.println("Gaming class");
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
