package com.onrender.pjmugilan.with.factorydesign;

public class NetBanking implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+" using Net Banking Payment");
    }
}
