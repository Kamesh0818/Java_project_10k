package com.OOPs.Demo;

public class Parent {
	
	void house() {
		System.out.println("Dad Have a House");
	}
}
	class Child extends Parent{
		void Car() {
			System.out.println("Son Have a Car");
		}
		public static void main(String[] args) {
			
			Child c= new Child();
			c.house();
			c.Car();
	}
}
