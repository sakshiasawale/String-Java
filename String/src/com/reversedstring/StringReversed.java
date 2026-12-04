package com.reversedstring;

public class StringReversed {

	public static void main(String[] args) {
		
		String str = "Sakshi";
		for (int i =str.length()-1;i >= 0;i--)
		{
			System.out.println(str.charAt(i));
		}
	}
}
