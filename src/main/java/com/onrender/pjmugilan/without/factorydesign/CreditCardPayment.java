package com.onrender.pjmugilan.without.factorydesign;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+" using Credit Card Payment");
    }
}
