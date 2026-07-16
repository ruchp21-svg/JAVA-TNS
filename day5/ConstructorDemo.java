package com.tns.day5;
import java.util.Scanner;
public class ConstructorDemo {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		 String name,city;
		 int id;
		 
		 System.out.println("Enter Customer Id : ");
		 id = s.nextInt();
		 s.nextLine();
		 
		 System.out.println("Enter Customer Name : ");
		 name = s.nextLine();
		 
		 System.out.println("Enter Customer City : ");
		 city = s.nextLine();
		 
		 System.out.println();
		 
		 // Default
		 Customer c1 = new Customer();
		 c1.setCustomerId(id);
		 c1.setName(name);
		 c1.setCustomerCity(city);
		 
		 // Parameterized
		 Customer c2 = new Customer(name,id,city);
		 System.out.println(c2);
		 s.close();
	}
}
