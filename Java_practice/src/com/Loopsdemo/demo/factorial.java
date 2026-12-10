package com.Loopsdemo.demo;
import java.util.*;


public class factorial {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int N=5;
		int fact = 1;
		for(int i=1;i<=N;i++) {
			fact=fact*i;
			System.out.println(fact);
		}
		
	}

}
