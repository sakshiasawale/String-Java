package com.compareobjectusinghashcode;

//Compare Objects Using equals() and hashCode()

public class Demo {

	public static void main(String[] args) {
		
		Demo d = new Demo();
		System.out.println("First Hashcode:"+d.hashCode());
		 
		Demo d1 = new Demo();
		System.out.println("Second Hashcode:"+d.hashCode());
		
	}
	
	
}
