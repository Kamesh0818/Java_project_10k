package com.accessmodifiers.demo;
class Student{
	public String name="Kamesh";
	private String Course="Java";
	protected String I_name="10000Coders";
	int age=24;
	public String getCourse() {
		return Course;
	}
	public void setCourse(String course) {
		Course = course;
	}
}

public class Accessmodifiers {
	public static void main(String[] args) {
		Student s=new Student();
		System.out.println("Name: "+s.name);
		System.out.println("Course: "+s.getCourse());
		System.out.println("Institute: "+s.I_name);
		System.out.println("Age: "+s.age);
	}
}

