package com.countcharacterforstring;

public class CharacterCount {

	public static void main(String[] args) {
		
		String str = "Sakshi";
		int count = 0;
		
		for(int i = 0;i <= str.length()-1;i++)
		{
			System.out.println(str.charAt(i));
			count++;
		}
		System.out.println("Count is:"+count);
	}
}
