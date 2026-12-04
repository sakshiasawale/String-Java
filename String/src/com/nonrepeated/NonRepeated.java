package com.nonrepeated;

public class NonRepeated {

	public static void main(String[] args) {
		
		String str = "Sakshi";
		
		for(int i = 0; i < str.length();i++)
		{
			
			if(str.substring(i+1).contains(str.charAt(i)+""))
			{
				System.out.println("Character is Repeat");
			}
			else
			{
				System.out.println("Character not Repeat");
			}
		}
	}
}
