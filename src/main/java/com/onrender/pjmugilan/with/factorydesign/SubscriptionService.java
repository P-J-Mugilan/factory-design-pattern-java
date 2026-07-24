package com.onrender.pjmugilan.with.factorydesign;

public class SubscriptionService {

    public void subscribe(int choice){
        Payment payment = PaymentFactory.getPayment(choice);

        payment.pay(2000);

        System.out.println("Subscription Activated");
    }
}
