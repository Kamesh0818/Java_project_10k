package com.operators.demo;
import java.util.*;


public class Logical {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		boolean c= a==b && b==a;
		boolean d= a>b || b>a;
//		boolean e= a>b != b<a;
		
		System.out.println("A==B AND B==A: "+c);
		System.out.println("A>B OR B>A: "+d);
//		System.err.println("A!=B: "+e);
		
	}

}
