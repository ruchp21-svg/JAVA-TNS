package com.tns.day4;

import java .util.Scanner;

public class PersonDemo {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Name : ");
		String name = s.next();
		
		System.out.println("Enter age : ");
		int age = s.nextInt();
		System.out.println("Enter age : ");
		String gender = s.nextLine();
		System.out.println("Enter age : ");
		int income = s.nextInt();
		
		System.out.println(income);
		System.out.println(age);
		System.out.println(name);
	}
}
