package com.classandobjects.demo;

public class Cat {
		String Name;
		String Breed;
		int age;
		int cost;
		String Sound;
		
		void meow() {
			System.out.println("Name: "+Name);
			System.out.println("Age: "+age);
			System.out.println("Cat Sound: "+Sound);
		}
		public static void main(String[] args) {
			
			Cat cat=new Cat();
			cat.Name="Spidy";
			cat.Breed="Rag Doll";
			cat.age=2;
			cat.cost=20000;
			cat.Sound="Meow Meow Meow";
			
			cat.meow();
		}
}
