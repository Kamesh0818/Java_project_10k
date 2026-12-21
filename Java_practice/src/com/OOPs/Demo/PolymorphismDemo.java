package com.OOPs.Demo;

public class PolymorphismDemo {
	
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	public static void main(String[] args) {
		
		//METHOD OVERLOADING
		PolymorphismDemo p= new PolymorphismDemo();
		System.out.println(p.add(2, 4));
		System.out.println(p.add(22,34,34));
		
	}

}
