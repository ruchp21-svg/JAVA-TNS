package com.tns.day15_exception;

public class StudentService 
{
    public void setMarks(Student student,int[] marks) throws InvalidMarksException// method declaration
    {
         for (int mark : marks)
         {
             if (mark < 0 || mark > 100)
             {
                 throw new InvalidMarksException("Invalid marks found: " + mark + ". Marks should be between 0 and 100 range.");
             }
         }
                 student.setMarks(marks);
                   calculatePercentage(student);
                }
//method to calculate
                private void calculatePercentage(Student student) {
                    int[] marks = student.getMarks();
                    int sum = 0;
                    for (int mark : marks) {
                        sum += mark;//120
                    }
                    float percentage = (float) sum / marks.length;
                    student.setPer(percentage);
                }
            }
