package com.stringequalmethod;

//Write a Java program to demonstrate the equals() method for comparing two objects.

public class Equal {

	String str ;
	
	public Equal(String str) {
		super();
		this.str = str;
	}
	
	
	public static void main(String[] args) {
		
		Equal e = new Equal("ABC");
		String e1 = "ABC";
		Equal e2 = new Equal("Abc");
		String e3 = "abc";
		Equal e4 = new Equal("ABC");
		String e5 = "ABC";
		
		System.out.println(e.equals(e1));
		System.out.println(e.equals(e2));
		System.out.println(e.equals(e3));
		System.out.println(e1.equals(e4));
		System.out.println(e1.equals(e5));
		
	}
	
}
