package com.tns.day8_final;

final class FinalClassDemo
{
    void show() {
        System.out.println("Final class cannot be inherited");
    }
}

class FinalChildClass extends FinalClassDemo//inheritance is not possible
{
    
}
public class FinalClass {
    public static void main(String[] args) {
        FinalClassDemo f= new FinalClassDemo();//object creation is possble
        f.show();//accessing data is also possible
    
    }

}