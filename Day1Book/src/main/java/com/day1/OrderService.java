package com.day1;

public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    public void pay(double amount){
        paymentService.pay(amount);
    }
}
