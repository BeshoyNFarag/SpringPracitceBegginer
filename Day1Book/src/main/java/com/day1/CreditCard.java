package com.day1;


public class CreditCard implements PaymentService {
    public void pay(double amount) {
        System.out.printf("Credit Card paid: %.1f%n", amount );
    }

}
