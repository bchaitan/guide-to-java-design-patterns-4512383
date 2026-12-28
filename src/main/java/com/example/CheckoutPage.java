package com.example;

public class CheckoutPage {

    private PaymentMethod paymentStrategy;

    public void payForItems(PaymentMethod paymentMethod){
            paymentMethod.pay();
    }
    



    

}
