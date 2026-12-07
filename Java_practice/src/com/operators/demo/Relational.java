package com.operators.demo;
import java.util.*;

public class Relational {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		boolean c= a==b;
		boolean d=a<b;
		boolean e=a>b;
		boolean f=a>=b;
		boolean g=a<=b;
		
		System.out.println("A is equal to B: "+c);
		System.out.println("A is Less than B: "+d);
		System.out.println("A is Greater than B: "+e);
		System.out.println("A is Greater tha or Equal to B: "+f);
		System.out.println("A is Less than or Equal to B: "+g);
		
		
//		if(a==b) {
//			System.out.println("A and B is Same");
//		}else if(a>b) {
//			System.out.println("A Greater than B");
//		}else if(a<b) {
//			System.out.println("A less than b");
//		}else {
//			System.out.println("Not Found");
//		}
	}

}
