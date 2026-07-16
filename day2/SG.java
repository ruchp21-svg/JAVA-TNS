package com.tns.day2;

public class SG {
	public static void main (String[] args) {
		SetterGetter obj = new SetterGetter();
		
		obj.setName("Ruel");
		obj.setNum(15);
		
		System.out.println("Name : "+obj.getName());
		System.out.println("Date : "+obj.getNum());
	}
}
