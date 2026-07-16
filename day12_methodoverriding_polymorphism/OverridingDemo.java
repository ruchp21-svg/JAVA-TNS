package com.tns.day12_methodoverriding_polymorphism;

public class OverridingDemo {
	public static void main(String[] args) {
		RBI r; // Dynamic Binding
		r = new HDFC();
		System.out.println(r.getRateOfInterest());
		r = new SBI();
		System.out.println(r.getRateOfInterest());
		r = new ICICI();
		System.out.println(r.getRateOfInterest());
	}
}
