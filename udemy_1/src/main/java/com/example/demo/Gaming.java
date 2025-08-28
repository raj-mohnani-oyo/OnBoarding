package com.example.demo;

public class Gaming {

    public static void main(String[] args) {
        MarioGame marioGame = new MarioGame();          
        GameRunner gameRunner = new GameRunner(marioGame);  
        gameRunner.run();                               
    }
}
