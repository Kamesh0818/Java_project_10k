package com.stringsdemo.Demo;
import java.util.*;

public class Palindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//INTEGER 
//		int num=sc.nextInt();
//		int original=num;
//		int reverse =0;
//		while(num>0) {
//			int digits=num%10;
//			reverse= reverse*10+digits;
//			num=num/10;
		//STRING
		String str=sc.next();
		String reverse="";
		for(int i=str.length()-1;i>=0;i--) {
			reverse=reverse+str.charAt(i);
		}if(str.equals(reverse)) {
			System.out.println("it is Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	}
	

}
