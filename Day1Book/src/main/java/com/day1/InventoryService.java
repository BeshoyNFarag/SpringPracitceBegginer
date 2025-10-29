package com.day1;

public class InventoryService {
    private PaymentService paymentService;

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    public void ship(){
        System.out.println("out of inventory after payment with " + paymentService.getClass().getSimpleName());

    }


}
