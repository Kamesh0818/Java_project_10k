package com.decisionmaking.demo;
import java.util.*;

public class Decisionmaking {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int marks=sc.nextInt();
		if(marks>=75) {
			System.out.println("Distinction: "+marks);
		}else if (marks<75 && marks>=35) {
			System.out.println("Pass: "+marks);
		}else {
			System.out.println("Fail: "+marks);
		}
		}
	}


