package com.stringequalmethodandequaltomethod;

//Write a Java program to demonstrate the difference between == and equals() when comparing objects.

public class EqualandEqualTo {

	String str;
	
	public EqualandEqualTo(String str) {
		super();
		this.str = str;
	}

	public static void main(String[] args) {
		
		EqualandEqualTo e = new EqualandEqualTo("ABC");
		String s1 = "ABC";
		EqualandEqualTo e2 = new EqualandEqualTo("abc");
		String s3 = "abc";
		String s4 = "abc";
		
		System.out.println(e.equals(s1));
		System.out.println(s3 == s4);
		System.out.println(e == e2);
		System.out.println(s3 == s4);
		System.out.println(s3.equals(s4));
		
	}
}
