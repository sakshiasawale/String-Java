package com.vowelsandconsontants;

public class VowelsAndConsontants {

	public static void main(String[] args) {
		String str = "Sakshi";
		
		int vowels = 0;
		int count = 0;
		
		str = str.toLowerCase();
		
		System.out.println(str);
		for(int i = 0 ; i <= str.length()-1;i++)
		{
			char ch = str.charAt(i);
			
			
				if(ch =='a'|| ch == 'i'|| ch == 'e' || ch == 'o' || ch == 'u')
				{
					vowels++;
				}
				else
				{
					count++;
				}
			
		}
		
		System.out.println("Vowels :"+vowels);
		System.out.println("Coount :"+count);
	}
}

