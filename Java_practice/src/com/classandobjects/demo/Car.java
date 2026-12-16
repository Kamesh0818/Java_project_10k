package com.classandobjects.demo;

public class Car {
		String Brand;
		int Modelyear;
		int cost;
		int TopSpeed;
		
		void display() {
			System.out.println("Car Brand: "+Brand);
			System.out.println("Car Model Year: "+Modelyear);
			System.out.println("Car cost: "+cost);
			System.out.println("Top Speed: "+TopSpeed);

		}
		
		public static void main(String[] args) {
			
			Car car=new Car();
			
			car.Brand="Toyato";
			car.Modelyear=2026;
			car.cost=800000;
			car.TopSpeed=180;
			
			Car car1=new Car();
			car1.Brand="BMW";
			car1.Modelyear=2024;
			car1.cost=9000000;
			car1.TopSpeed=280;
			
			car.display();	
			car1.display();
		}

	}
