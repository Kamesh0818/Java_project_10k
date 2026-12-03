package com.typecasting.demo;

public class typecasting {
	public static void main(String[] args) {
		
//		int total=7;
//		int count=2;
//		
//		double avg=(double)total/count; //WIDENING
//		System.out.println("Avg: "+avg);
//		
//		double round= 9.99; //NARROWING
//		int A = (int) round;
//		System.out.println("Round: "+ A);
		
		int math_marks=98;
		int english_marks=92;
		int computer_marks=96;
		int total=math_marks+english_marks+computer_marks;
		
		float avg= (float)total/3;
		
		System.out.println("Average Marks: "+avg);
		
		
	}

}
