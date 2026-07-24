package com.onrender.pjmugilan.with.factorydesign;

public class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+" using UPI Payment");
    }
}
