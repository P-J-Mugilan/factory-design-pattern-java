package com.onrender.pjmugilan.with.factorydesign;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+" using Credit Card Payment");
    }
}
