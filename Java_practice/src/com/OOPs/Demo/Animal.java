package com.OOPs.Demo;

class Animal {
	void Sound() {
		System.out.println("Animal Makes Sound Loudly");
	}
	
}

class Dog extends Animal { 
	
//	MeTHOD OVERING
	void Sound() {
		System.out.println("Dogs Sounds like Bow Bow");
	}
	public static void main(String[] args) {
		Animal a=new Dog();
		
		a.Sound();
	}
	
}


