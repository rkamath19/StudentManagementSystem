package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("***** Student Management System *****");
		
		Student s1 = new Student("Raj Kumar", 19, "S-123");
		s1.enrollCourse("Java");
		s1.enrollCourse("Python");
		s1.enrollCourse("Javascript");
		//s1.enrollCourse("C#");
		
		//System.out.println(s1);	//Prints the toString() method	
		s1.printStudentInfo();
		
		Student s2 = new Student("Sonu Sharma", 30, "S-223");
		s2.enrollCourse("Python");
		
		//System.out.println(s2);
		s2.printStudentInfo();
		
		Student s3 = new Student("Salman Khan", 27, "S-323");
		s3.enrollCourse("Javascript");
		
		//System.out.println(s3);
		s3.printStudentInfo();
		
	}

} 
