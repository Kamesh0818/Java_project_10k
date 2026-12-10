package com.Loopsdemo.demo;

public class forloopdemo {

	public static void main(String[] args) {
		
			//Reverse Right angle		
//		for(int k=5;k>=1;k--) {
//			for(int l=1;l<=k;l++) {
//			System.out.print("*");
//			}
//			System.out.println("");
//		}
		
			//Right angle;		
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println("");
//		}
		
		
			//Triangle
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=5-i;j++) {
//				System.out.print(" ");
//			}
//			for(int k=1;k<=(2*i-1);k++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
//	}

		
		
			//Solid Rectangle
		
//		for(int i=5;i<=5;i++) {
//			for(int j=1;j<=5;j++) 
//		{
//			System.out.print("*");
//		}
//		System.out.println(" ");
//		}
		
			//Hallow Rectangle
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if(i==1||j==1||i==5||j==5) {  // where the condition is true there are print *
					System.out.print("*");
				}else {
					System.out.print(" ");   //else print space
				}
				
			}
			System.out.println(" ");  // this is for nextline
		}
	}
}

