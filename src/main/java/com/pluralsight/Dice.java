package com.pluralsight;

public class Dice {
    public static void main(String[] args) {
        Dice dice = new Dice();

        int i = 1;
        int twoCounter = 0;
        int fourCounter = 0;
        int sixCounter = 0;
        int sevenCounter = 0;
        while(i <= 100) {
            int roll1 = dice.roll();
            int roll2 = dice.roll();
            int sum = roll1 + roll2;
            System.out.println("Roll"+ i + ":" + roll1 + " - " + roll2 + " Sum: " + sum);

            if (sum == 2){
                twoCounter+= 1;
            } else if (sum == 4) {
                fourCounter+= 1;
            } else if (sum == 6) {
                sixCounter+= 1;
            } else if (sum == 7) {
                sevenCounter+= 1;
            }

//            if (i == 100){
//                System.out.println("You rolled " + twoCounter + " 2s, " + fourCounter + " 4s, " + sixCounter + " 6s, " + sevenCounter + " 7s.");
//            }

            i++;
        }
        System.out.println("You rolled " + twoCounter + " 2s, " + fourCounter + " 4s, " + sixCounter + " 6s, " + sevenCounter + " 7s.");

    }

    public static int roll() {
        return (int)(Math.random() * 6) + 1;
    }
}
