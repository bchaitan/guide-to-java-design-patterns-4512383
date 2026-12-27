package com.example;

public abstract class ATM {

    public ATM nextATMDispenser; 
    public ATM(ATM nextATMDispenser) {
        this.nextATMDispenser = nextATMDispenser;
    }


    public abstract void dispense(WithdrawalRequest request);

}
