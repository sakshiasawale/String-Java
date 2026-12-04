package com.uppercaseandlowercasecount;

public class UppercaseAndLowercaseCount {

	public static void main(String[] args) {
		
		String str="SakshiAsawale";
		
		int upperCount = 0;
		int lowerCount = 0;
		
		for(int i = 0; i <str.length()-1;i++)
		{
			char ch=str.charAt(i);
			if(ch >= 'A' && ch<='Z' )
			{
				upperCount++;
			}
			else
			{
				lowerCount++;
			}
		}
		System.out.println("Upper Count:"+upperCount);
		System.out.println("Lower Count:"+lowerCount);
	}
}
