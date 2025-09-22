package com.lcwd.test.services;

public class CalculatorService {
    public  int addTwoNumbers(int a,int b){
        return a+b;
    }

    public  int productTwoNumbers(int a,int b){
        return a*b;
    }

    public  int divideTwoNumbers(int a,int b){
        if (b == 0) throw new IllegalArgumentException("Divisor cannot be zero");
        return a / b;
    }
}
