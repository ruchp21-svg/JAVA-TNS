package com.tns.day15_exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Executor {

    public static void main(String[] args) {
        try {
            @SuppressWarnings("resource")
            Scanner sc = new Scanner(System.in);
            // Accept student details
            Student student = new Student();
            System.out.println();
            System.out.println("Enter the roll no: ");
            int rollNo = sc.nextInt();
            student.setRollNo(rollNo);
            System.out.println("Enter your name: ");
            String name = sc.nextLine();
            sc.nextLine();
            student.setName(name);
            System.out.println("Enter the no.of subjects ");
            int sub = sc.nextInt();
            if (sub > 0) {
                student.setNoOfSubjects(sub);//4
                System.out.println("enter the marks for " + sub);
                int[] marks = new int[sub];
                for (int i = 0; i < sub; i++)
                    marks[i] = sc.nextInt();

                StudentService studentService = new StudentService();//object
                studentService.setMarks(student, marks);//call setmarks method
                System.out.println(student);
            } else
                System.out.println("Enter valid subjects");

        } catch (InvalidMarksException e)//userdefined 
        {
            // e.printStackTrace();
            System.err.println(e.getMessage());
        }

        catch (InputMismatchException e) //builtexception
        {

            // e.printStackTrace();
            System.err.println("Enter Valid Input");
        }

    }
}
