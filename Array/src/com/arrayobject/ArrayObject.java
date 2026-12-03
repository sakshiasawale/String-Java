package com.arrayobject;

//Write a Java program to create an array of objects and display all object details.

public class ArrayObject {

	public static void main(String[] args) {
		
		Student [] arrayOfStudents = new Student[3];
		arrayOfStudents[0]= new Student(101,"Sakshi","pune");
		arrayOfStudents[1]=new Student(102,"Tejaswini","Vadgoan");
		arrayOfStudents[2]=new Student(103,"Sauraksha","Lonavala");
		
		for (Student student : arrayOfStudents) {
//			System.out.println(student.id+student.name+student.address);
			student.displayStudentDetails();
		}
	}
	
}
