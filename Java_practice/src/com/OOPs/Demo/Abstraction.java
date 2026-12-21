package com.OOPs.Demo;

abstract class Abstraction {
	
	abstract void  Sound();
	
	void eat() {
		System.out.println("Dog Eating Pedigre");
	}
}
class Elephant extends Abstraction{
	void Sound() {
		System.out.println("Animal Makes Sounds Loudly");
	}
	
public static void main(String[] args) {
	
	Elephant a=new Elephant();
	a.eat();
	a.Sound();
}
	
}
