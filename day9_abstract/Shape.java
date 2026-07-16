package com.tns.day9_abstract;

public abstract class Shape {
	protected float area;
	
	abstract void calArea(); // declaration
	
	void show() {			//concrete
		System.out.println("Area of Shape is "+area);
	}
}
