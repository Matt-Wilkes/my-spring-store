package com.mattwilkes.moshstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service //Tell spring to manage objects of type OrderService
public class OrderService {

    private PaymentService paymentService;

//    @Autowired // spring autowires the class with its dependencies
    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    public void placeOrder(){
        paymentService.processPayment(10);
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
