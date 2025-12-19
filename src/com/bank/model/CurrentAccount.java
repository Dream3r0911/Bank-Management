package com.bank.model;

import com.bank.constants.AccountType;

public class CurrentAccount extends Account{
    private static final double MAX_BALANCE = 1000000;


    public CurrentAccount(User user, double balance) {
        super(user, balance, AccountType.CURRENT);
    }

    public double getMaxBalance(){
        return MAX_BALANCE;
    }
}
