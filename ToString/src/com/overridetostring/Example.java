package com.overridetostring;

public class Example {

	
	int id = 29;
	String name = "Sakshi";
	
	public String toString()
	{
		return id +" "+ name;
	}
	
	public static void main(String[] args) {
		Example e = new Example();
		System.out.println(e);
	}
}
