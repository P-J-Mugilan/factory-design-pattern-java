package com.onrender.pjmugilan.without.factorydesign;

import java.util.Scanner;


/**
 *
 *
 * problems
 * >    Main class knows every payment class
 * >    Tight coupling
 * >    Long if-else blocks
 * >    Every new payment method requires changes in main class
 * >    violates the open/close principle.
 *
 *
 */

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

//        System.out.println("1. UPI");
//        System.out.println("2. Credit Card");
//        System.out.println("3. Net Banking Payment");
//
//
//        System.out.println("Choose your option");
//        int choice = input.nextInt();

        OrderService orderService = new OrderService();

        RefundService refundService = new RefundService();

        SubscriptionService subscriptionService = new SubscriptionService();

        orderService.placeOrder(1);

        refundService.refund(2);

        subscriptionService.subscribe(3);




    }
}
