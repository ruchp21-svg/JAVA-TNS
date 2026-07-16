package com.tns.day9_abstract;

public class AbstractDemo {
	public static void main(String[] args) {
		Square s = new Square();
		Rectangle r = new Rectangle();
		
		s.calArea();
		s.show();
		r.calArea();
		r.show();
	}
}
