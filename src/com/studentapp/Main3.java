package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {
	
	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("***** Student Management System *****");
		
		studentList = new ArrayList<Student>();
		
		Student s1 = new Student("Raj Kumar", 19, "S-123");
		s1.enrollCourse("Java");
		s1.enrollCourse("Python");
		s1.enrollCourse("Javascript");
		//s1.enrollCourse("C#");
				
		Student s2 = new Student("Sonu Sharma", 30, "S-223");
		s2.enrollCourse("Python");
		
		Student s3 = new Student("Bismillah Khan", 27, "S-323");
		s3.enrollCourse("Javascript");
		
		Student s4 = new Student("Ajinkya Gaikwad", 23, "S-423");
		s4.enrollCourse("Java");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
		Student result = findStudentById("S-523");
		System.out.println("Result: " +result);
		
		sortByName();
	}
	
	private static void sortByName() 
	{
		Comparator<Student> studentNameComparator = (o1, o2) ->  o1.getName().compareTo(o2.getName());
				
		/*
		 * new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
		};			
		 */	
				
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findStudentById(String studentId) 
	{
		Student result = null; 
			try 
			{
				result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
				.findFirst().orElseThrow(() -> new RuntimeException("No Data Found"));
			}
			catch(RuntimeException e) 
			{		
				System.err.println("Student with ID " +studentId+ " not found!");
			}
		return result;
	}
	
	

} 
