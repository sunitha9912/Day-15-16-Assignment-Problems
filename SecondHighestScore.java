package com.codegnan.Day15and16;

public class SecondHighestScore {
	
	    public static void main(String[] args) {
	        int[] runs = {50, 75, 100, 25};
	        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

	        for (int score : runs) {
	            if (score > first) {
	                second = first;
	                first = score;
	            } else if (score > second && score != first) {
	                second = score;
	            }
	        }
	        System.out.println("Second highest score: " + second);
	    }
	}



