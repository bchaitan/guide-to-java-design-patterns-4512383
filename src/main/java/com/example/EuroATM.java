package com.example;

public class EuroATM extends ATM {

    public EuroATM(ATM nextATMDispenser) {
        super(nextATMDispenser);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if (request.getCurrency() == WithdrawalRequest.Currency.EUR) {
            System.out.println("Dispensing €" + request.getAmount());
        } else {
            if (nextATMDispenser != null) {
                nextATMDispenser.dispense(request);
            }
        }
    }
}
