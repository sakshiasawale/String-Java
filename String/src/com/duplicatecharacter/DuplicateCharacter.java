package com.duplicatecharacter;

public class DuplicateCharacter {

	public static void main(String[] args) {
		
		String str = "SakshiAsawale";

		
		for(int i = 0; i <= str.length()-1;i++)
		{
			
			for(int j = i + 1; j < str.length();j++)
			{
				if(str.charAt(i)==str.charAt(j))
				{
					System.out.println("Duplicate Value:"+str.charAt(i));
					break;
				}
			}
			
		}
	}
}
