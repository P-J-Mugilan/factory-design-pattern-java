package com.onrender.pjmugilan.with.factorydesign;


/**
 * All services delegate object creation to one place
 */
public class PaymentFactory {

    public static Payment getPayment(int choice){

        if(choice==1){
            return new UPIPayment();
        } else if(choice==2){
            return new CreditCardPayment();
        } else if(choice==3){
            return new NetBanking();
        }
        return null;

    }

}
