package com.minimumcharacteroccuring;

public class MinimumCharacter {

	public static void main(String[] args) {
		String str ="Sakshiiii";
		int minCount = str.length()+1;
		String minChar ="";
		
		for(int i = 0; i <str.length();i++)
		{
			int count = 0;
			
			for(int j = 0; j <str.length();j++)
			{
				if(str.charAt(i)== str.charAt(j))
				{
					count++;
				}
			}
			if(count < minCount)
			{
				minCount = count;
				 minChar =String.valueOf(str.charAt(i));
			}
		}
		System.out.println("Max Character is :"+minChar);
		System.out.println("Max Count is :"+minCount);
	
	}
}
