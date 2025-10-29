package com.day1;

public class Paypal implements PaymentService {
    public void pay(double amount) {
        System.out.printf("Paypal paid: %.2f%n", amount );
    }
}
