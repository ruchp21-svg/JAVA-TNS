package com.tns.day6_inheritance;

public class Student extends Citizen {
	private int rollNo;
	private String collegeName;
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getCollegeName() {
		return collegeName;
	}
	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}
	
	public Student(String name, String aadharNo, String address, long phno,int rollNo,String collegeName) {
        super(name, aadharNo, address, phno);//calls the parent constructor
        
    }
    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", collegeName=" + collegeName + ", getName()=" + getName()
                + ", getAadharNo()=" + getAadharNo() + ", getAddress()=" + getAddress() + ", getPhno()=" + getPhno()
                + "]";
    }
}
