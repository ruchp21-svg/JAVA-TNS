//    15 June 2026

package com.tns.day5;

public class Customer {
	private String Name;
	private int customerId;
	private String customerCity;
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getCustomerCity() {
		return customerCity;
	}
	public void setCustomerCity(String customerCity) {
		this.customerCity = customerCity;
	}
	
	// Default Constructor
	public Customer() {
		System.out.println("Default Constructor");
	}
	// Parameterized Constructor
	public Customer(String name, int customerId, String customerCity) {
		System.out.println("Im PC");
		this.Name = name;
		this.customerId = customerId;
		this.customerCity = customerCity;
	}
	@Override
	public String toString() {
		return "Customer [Name=" + Name + ", customerId=" + customerId + ", customerCity=" + customerCity + "]";
	}
	
	
}
