package com.tns.day14_exception;

import java.util.Scanner;

public class MultipleCatchDemo {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		try {
			System.out.println("Enter the Num 1 : ");
			int num = s.nextInt();
			
			System.out.println("Enter the Num 2 : ");
			int divisor = s.nextInt();
			
			int res = num/divisor;
			System.out.println("Result = "+res);
		}
		catch(NumberFormatException e) {
			System.out.println("Invalid input, retry by num only");
		}
		catch(ArithmeticException e) {
			System.out.println("Divide by zero exception");
		}
		catch(Exception e) {
			System.out.println();
		}
	}
}
