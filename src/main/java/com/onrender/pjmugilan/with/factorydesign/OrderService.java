package com.onrender.pjmugilan.with.factorydesign;

public class OrderService {

    public void placeOrder(int choice) {
        Payment payment = PaymentFactory.getPayment(choice);

        payment.pay(2000);

        System.out.println("Order placed");
    }
}
