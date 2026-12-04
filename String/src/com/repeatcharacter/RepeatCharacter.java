package com.repeatcharacter;

public class RepeatCharacter {

	public static void main(String[] args) {
		
		String str = "Sakshiiii";
		
		for(int i = 0; i < str.length()-1;i++)
		{
			if(str.substring(i+1).contains(str.charAt(i)+""))
			{
				System.out.println("Repeated Char");
			}
			else
			{
				System.out.println("Not repeat");
			}
		}
	}
}
