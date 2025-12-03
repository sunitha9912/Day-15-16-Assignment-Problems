package com.codegnan.Day15and16;

public class RotateLeft {
	
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3};
	        int first = arr[0];

	        for (int i = 0; i < arr.length - 1; i++)
	            arr[i] = arr[i + 1];

	        arr[arr.length - 1] = first;

	        System.out.print("[");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i]);
	            if (i < arr.length - 1) System.out.print(", ");
	        }
	        System.out.println("]");
	    }
	}



