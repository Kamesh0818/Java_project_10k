package com.decisionmaking.demo;
import java.util.*;

public class LargestofThreenum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		
		if(num1>num2 && num1>num3) {
			System.out.println(num1+" is Largest value");
		}else if(num2>num3) {
			System.out.println(num2+" is Largest value");
		}else {
			System.out.println(num3+" is Largest value");
		}
		
	}

}
