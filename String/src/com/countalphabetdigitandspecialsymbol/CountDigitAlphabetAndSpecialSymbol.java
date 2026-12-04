package com.countalphabetdigitandspecialsymbol;

public class CountDigitAlphabetAndSpecialSymbol {

	public static void main(String[] args) {
		
		String str = "Sakshi@29Asawale$2004";
		
		int alphaCount = 0;
		int digitCount = 0;
		int symbolCount = 0;
		str = str.toUpperCase();
		System.out.println(str);
		
		for(int i = 0; i <= str.length()-1;i++)
		{
			
			char ch = str.charAt(i);
			
			if(ch >= 'A' && ch <= 'Z')
			{
				alphaCount++;
				
			}
			else if(ch >= '0' && ch <= '9')
			{
				digitCount++;
				
			}
			else
			{
				symbolCount++;
			}
		}
		System.out.println("Alphabet Count:"+alphaCount);
		System.out.println("Digit Count:"+digitCount);
		System.out.println("Symbol Count:"+symbolCount);
	}
}
