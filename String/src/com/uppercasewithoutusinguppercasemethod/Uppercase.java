package com.uppercasewithoutusinguppercasemethod;

public class Uppercase {

	public static void main(String[] args) {
		
		String str = "Sakshi";
		String Uppercase = "";
		
		for(int i = 0; i <= str.length()-1;i++)
		{
			char ch = str.charAt(i);
			
			if(ch >= 'a' && ch <= 'z')
				
				ch = (char) (ch - 32);
			{
				Uppercase = Uppercase + ch;
			}
		}
		System.out.println("Uppercase is:"+Uppercase);
	}
}
