package com.scanner.demo;

import java.util.Scanner;

public class scannerclass {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//nextInt();
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a+b;
		System.out.println("Sum of Two num: "+c);
//		
		//nextLong();
		
		long d=sc.nextLong();
		long e=sc.nextLong();
		long f=d+e;
		System.out.println("Long values: "+f);
		
		//nextDouble();
		
		double r= sc.nextDouble();
		double s=sc.nextDouble();
		double t= r+s;
		System.out.println("Double value: "+t);
		
		//nextFloat();
		
		float m=sc.nextFloat();
		float n=sc.nextFloat();
		float o=m+n;
		System.out.println("Float value: "+o);

		//nextByte() / nextShort()
		
		byte p=sc.nextByte();
		byte q=sc.nextByte();
		short z=(short) (p+q);
		
		System.out.println("Byte value: "+z);
		
		//Sc.next()
		
		String name=sc.next();
		System.out.println("String: "+name);
		
		//sc.nextLine()
		
		String fullname=sc.nextLine();
		System.out.println("nextLine String: "+fullname);
		
		boolean YrN=sc.nextBoolean();
		System.out.println("Are you Graduate: "+YrN);
	
				
	}

}
