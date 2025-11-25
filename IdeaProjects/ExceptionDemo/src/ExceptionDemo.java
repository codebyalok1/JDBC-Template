package com.demo;

public class ExceptionDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;
        int result = 0;

        try {
            result = a / b;
            System.out.println("Result: "+result);
        } catch (ArithmeticException e) {
            System.out.println("Exception: "+e.getMessage());
            System.out.println("Error: Cannot divide by zero!");
        }
    }
}