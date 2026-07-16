package com.tns.day13_exceptions;

public class TryCatchDemo {

	public static void main(String[] args) {
		System.out.println("I am in Main Method");
		int res;
		try {
			res = TryCatchExample.performDivision(12, 0);// exception
			if(res!=0)
				System.out.println("Division is "+res);
			
			System.out.println("------------------------------");
			res = TryCatchExample.performDivision(12, 3);
			if(res!=0)
				System.out.println("Division is "+res);
		}
		catch(Exception e) {
			System.out.println("The Exception is "+e.getMessage());
		}
		System.out.println("Out of the Exception");
		System.out.println("Exception got caught...!");
	}
}
