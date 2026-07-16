package com.tns.day6_multilevel_inheritence;

public class Vehicle {
	 public static void main(String[] args) {
	        Car c = new Car();
	        c.vehicleType();
	        
	        Maruti m = new Maruti();
	        m.brand();
	        m.speed();
	        m.vehicleType();
	        
	        Maruti_800 m1 = new Maruti_800();
	        m1.speed();//maruti800
	        m1.brand();//Maruti
	        m1.vehicleType();//car

	    }
}
