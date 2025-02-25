package com.model;


import java.util.Random;

public class Game {
    private int score;
    private int lastRoll;
    private int rollsLeft;

    public Game() {
        this.score = 0;
        this.lastRoll = -1;
        this.rollsLeft = 20; // 20 lancés max
    }

    public int rollDice() {
        if (rollsLeft <= 0) return -1;

        Random rand = new Random();
        int roll = rand.nextInt(6) + 1; // Génère un nombre entre 1 et 6

        if (roll == lastRoll) {
            score += 20; // Bonus si le même nombre apparaît 2 fois
        }

        lastRoll = roll;
        rollsLeft--;

        return roll;
    }

    public int getScore() { return score; }
    public int getRollsLeft() { return rollsLeft; }

    public void setScore(int score) {
        this.score = score;
    }

    public void setLastRoll(int lastRoll) {
        this.lastRoll = lastRoll;
    }

    public void setRollsLeft(int rollsLeft) {
        this.rollsLeft = rollsLeft;
    }
}
