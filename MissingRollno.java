package com.codegnan.Day15and16;

public class MissingRollno {
	
	    public static void main(String[] args) {
	        int[] rolls = {1, 2, 4, 5};  // Example input
	        int n = rolls.length + 1;     // One number missing
	        int expectedSum = n * (n + 1) / 2;
	        int actualSum = 0;

	        for (int num : rolls)
	            actualSum += num;

	        System.out.println("Missing number: " + (expectedSum - actualSum));
	    }
	}



