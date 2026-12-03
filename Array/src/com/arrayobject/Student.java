package com.arrayobject;

//Write a Java program to create an array of objects and display all object details.

public class Student {

	int id;
	String name;
	String address;
	public Student(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Student Id is:"+id);
		System.out.println("Student Name is:"+name);
		System.out.println("Student Address is:"+address);
	}
}
