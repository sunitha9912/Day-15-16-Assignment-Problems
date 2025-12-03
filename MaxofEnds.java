package com.codegnan.Day15and16;

public class MaxofEnds {
	
	    public static void main(String[] args) {
	        int[] arr = {11, 5, 9};
	        int max = Math.max(arr[0], arr[arr.length - 1]);

	        for (int i = 0; i < arr.length; i++)
	            arr[i] = max;

	        System.out.print("[");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i]);
	            if (i < arr.length - 1) System.out.print(", ");
	        }
	        System.out.println("]");
	    }
	}



