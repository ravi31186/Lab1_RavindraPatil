package com.rp.lab1.diceGame;

import java.security.SecureRandom;
import java.util.Scanner;

public class DiceRoller {

	public static void main(String[] args) {
		
		 System.out.print("Enter the number of dice: ");

	        Scanner input = new Scanner(System.in);
	        int numberOfDice = input.nextInt();

	        System.out.print("Hey Ravindra! You rolled: ");
	       
	        
	        int total = rollDice(numberOfDice);
	        int goalNumber = 0;
	        	        
	        
	        if (playerWins(total)) {
	            System.out.println("You win ");
	        } else if (playerLosses(total)) {
	            System.out.println("You lost ");
	        } else {
	        	goalNumber = total;
	        
	        	while(true) {
	        		input.nextLine();
		            total = rollDice(numberOfDice);
	        		
	        		if (total == goalNumber) {
	        			 System.out.println("You win ");
	        			 break;
	        		} else if (total == 13) {
	        			 System.out.println("You lost ");
	        			 break;
	        		} else {
	        			 System.out.println("Please hit enter to roll again ");
	        		}
	        	}
	        	
	        }
	        
	        input.close();
	    }
	
	
	public static int rollDice(int numberOfDice) {
		 int total = 0;
	     int randomNumber = 0;
		
        SecureRandom ranNum = new SecureRandom();
		
		for (int i = 0; i < numberOfDice; i++) {
            randomNumber = ranNum.nextInt(6) + 1;
            total = total + randomNumber;
            System.out.print(randomNumber);
            System.out.print(" ");
        }
		
        System.out.println("Total: " + total);

		return total;
	}
	
	public static boolean playerWins(int dieSum) {
		return (dieSum == 7 || dieSum == 11 || dieSum == 15 || dieSum == 21);
	}
	
	public static boolean playerLosses(int dieSum) {
		return (dieSum == 10 || dieSum == 12 || dieSum == 19 || dieSum == 20 || dieSum == 22 || dieSum == 24 || dieSum == 13);
	}

	
}
