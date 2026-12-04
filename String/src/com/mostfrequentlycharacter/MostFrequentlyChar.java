package com.mostfrequentlycharacter;

public class MostFrequentlyChar {

	public static void main(String[] args) {
		
		String str ="Sakshiiii";
		int maxCount = 0;
		String maxChar ="";
		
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
			if(count > maxCount)
			{
				maxCount = count;
				 maxChar =String.valueOf(str.charAt(i));
			}
		}
		System.out.println("Max Character is :"+maxChar);
		System.out.println("Max Count is :"+maxCount);
	}
}
