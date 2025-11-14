package com.game;

import java.util.*;

public class GuessingGame {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Random random = new Random();

	        int generatedNumber = random.nextInt(100) + 1; // random 1–100
	        int attempts = 0;

	        System.out.println("===== Guess The Number (With Smart Hints) =====");
	        
	        while (true) {
	            System.out.print("Enter your guess (1–100): ");
	            int guess = sc.nextInt();
	            attempts++;

	            if (guess == generatedNumber) {
	                System.out.println("🎉 Correct! You guessed the number in " + attempts + " attempts.");
	                break;
	            }

	            // Higher or lower hint
	            if (guess < generatedNumber) {
	                System.out.println("Hint: Go Higher!");
	            } else {
	                System.out.println("Hint: Go Lower!");
	            }

	            // Smart distance-based hints
	            int difference = Math.abs(generatedNumber - guess);

	            if (difference <= 5) {
	                System.out.println("🔥 Very Close!");
	            } else if (difference <= 10) {
	                System.out.println("✨ Close!");
	            } else if (difference <= 20) {
	                System.out.println("🌡 Far!");
	            } else {
	                System.out.println("❄ Very Far!");
	            }

	            System.out.println("----------------------------------");
	        }

	        sc.close();
	    }
	}
