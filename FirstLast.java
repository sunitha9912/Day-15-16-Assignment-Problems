package com.codegnan.Day15and16;

public class FirstLast {
	
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 4};
	        int[] result = {arr[0], arr[arr.length - 1]};

	        System.out.print("[");
	        for (int i = 0; i < result.length; i++) {
	            System.out.print(result[i]);
	            if (i < result.length - 1) System.out.print(", ");
	        }
	        System.out.println("]");
	    }
	}



