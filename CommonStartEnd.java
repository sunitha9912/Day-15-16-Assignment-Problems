package com.codegnan.Day15and16;

public class CommonStartEnd {
	
	    public static void main(String[] args) {
	        int[] a = {1, 2, 3};
	        int[] b = {7, 3};

	        boolean same = (a[0] == b[0]) || (a[a.length - 1] == b[b.length - 1]);
	        System.out.println(same);
	    }
	}



