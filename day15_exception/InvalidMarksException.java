package com.tns.day15_exception;

public class InvalidMarksException extends Exception
{
    public InvalidMarksException(String message)
    {
        super(message);
    }
}