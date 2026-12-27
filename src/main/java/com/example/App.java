package com.example;

public class App {
    private static ATM createATMChain() {
        ATM euroATM = new EuroATM(null);
        ATM usdATM = new UsDollarATM(euroATM);
        return usdATM;
    }

    public static void main(String[] args) {
        var request = new WithdrawalRequest(20, WithdrawalRequest.Currency.USD);
        var atm = createATMChain();
        atm.dispense(request);
    }

}
