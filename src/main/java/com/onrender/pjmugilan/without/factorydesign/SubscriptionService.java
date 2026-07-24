package com.onrender.pjmugilan.without.factorydesign;

public class SubscriptionService {

    public void subscribe(int choice){
        Payment payment = null;

        if(choice==1){
            payment = new UPIPayment();
        } else if(choice==2){
            payment = new CreditCardPayment();
        } else  if(choice==3){
            payment = new NetBanking();
        }
        payment.pay(2000);

        System.out.println("Order subscribed");
    }
}
