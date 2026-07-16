package com.tns.day13_exceptions;

import java.util.Scanner;

public class FinallyDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number : ");
        try
        {
            int number=scanner.nextInt();
            System.out.println(number % 2 == 0 ? number + " is Even" : number + " is Odd");
        }
        catch(Exception e)
        {
            System.out.println("the exception is:"+e.getMessage());
        }
        finally
        {
            System.out.println("if exception is caught or not finally will execute");
        }
        

    }

}
