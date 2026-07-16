package com.tns.day11_markerinterface;

public class InterfaceDemo {

    public static void main(String[] args) {
        Student s = new Student(101,"Leo",12000,"JAVA");
        System.out.println(s);
        if(s instanceof Registerable)
            System.out.println("Student is registered for the course.");
        else
            System.out.println("Student is not registered for the course.");
    }
}
