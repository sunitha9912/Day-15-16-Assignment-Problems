package com.codegnan.Day15and16;

public class ExtendArray {
	
	    public static void main(String[] args) {
	        int[] arr = {4, 5, 6};
	        int[] newArr = new int[arr.length * 2];
	        newArr[newArr.length - 1] = arr[arr.length - 1];

	        System.out.print("[");
	        for (int i = 0; i < newArr.length; i++) {
	            System.out.print(newArr[i]);
	            if (i < newArr.length - 1) System.out.print(", ");
	        }
	        System.out.println("]");
	    }
	}



