package com.onrender.pjmugilan.with.factorydesign;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("1. UPI");
//        System.out.println("2. Credit Card");
//        System.out.println("3. Net Banking Payment");
//
//
//        System.out.println("Choose your option");
//        int choice = input.nextInt();
//
//        Payment payment = PaymentFactory.getPayment(choice);
//
//        if(payment == null){
//            System.out.println("Payment not found");
//            return;
//        }
//
//        payment.pay(20000);




        OrderService orderService = new OrderService();

        RefundService refundService = new RefundService();

        SubscriptionService subscriptionService = new SubscriptionService();

        orderService.placeOrder(2);

        refundService.refund(1);

        subscriptionService.subscribe(3);
    }
}
