package com.pluralsight;

public class Dice {
    public static void main(String[] args) {
        Dice dice = new Dice();

        int i = 1;
        while(i <= 100){
            int roll1 = dice.roll();
            int roll2 = dice.roll();
            System.out.println("Roll"+ i + ":" + roll1 + " - " + roll2 + " Sum: " + (roll1 + roll2));
            i++;
        }

    }

    public static int roll() {
        return (int)(Math.random() * 6) + 1;
    }
}
