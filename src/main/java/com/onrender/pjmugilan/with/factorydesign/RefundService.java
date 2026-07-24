package com.onrender.pjmugilan.with.factorydesign;

public class RefundService {

    public void refund(int choice) {
        Payment payment = PaymentFactory.getPayment(choice);

        payment.pay(2000);

        System.out.println("refund completed");
    }
}
