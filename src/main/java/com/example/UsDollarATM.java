package com.example;

public class UsDollarATM extends ATM {

    public UsDollarATM(ATM nextATMDispenser) {
        super(nextATMDispenser);
    }

    @Override
    public void dispense(WithdrawalRequest request) {
        if (request.getCurrency() == WithdrawalRequest.Currency.USD) {
            System.out.println("Dispensing $" + request.getAmount());
        }else {
            if (nextATMDispenser != null) {
                nextATMDispenser.dispense(request);
            }
        }
    }


}
