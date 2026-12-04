package com.palindromstring;

public class Palindrome {

	public static void main(String[] args) {
		
		String str = "MADAM";
		String rev = "";
		
		for(int i = str.length()-1;i>=0;i--)
		{
			rev =rev +str.charAt(i);
			
		}
		System.out.println(rev);
		System.out.println(str);
		if(str .equals(rev))
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not Palindrome");
		}
	}
	
	
	
}
