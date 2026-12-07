package com.decisionmaking.demo;
import java.util.*;

public class EvenOdd {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int value =sc.nextInt();
		
		if(value%2==0) {
			System.out.println("Value is Even Number: "+value);
		}else {
			System.out.println("Value is Odd Number: "+value);
		}
	}

}
