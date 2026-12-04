package com.swaptonumbers;

public class SwapNumbers {

	public static void main(String[] args) {
		
		String s = "Sakshi";
		String s1 = "Asawale";
		
		System.out.println("===Before Swapping ======");
		System.out.println(s);
		System.out.println(s1);
		
		s = s.concat(s1);
		
		s1 = s.substring(0,s.length()-s1.length());
		s = s.substring(s1.length());
		System.out.println("=====After Swapping=====");
		System.out.println(s);
		System.out.println(s1);
	}
}
