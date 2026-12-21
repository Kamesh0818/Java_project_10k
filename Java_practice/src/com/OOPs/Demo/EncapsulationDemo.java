package com.OOPs.Demo;

public class EncapsulationDemo {
	
	private int age;
	private String Name;
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	
	public static void main(String[] args) {
		EncapsulationDemo e=new EncapsulationDemo();
		e.setAge(24);
		e.setName("Kamesh");
		System.out.println(e.getAge());
		System.out.println(e.getName());
		
	}

}
