package com.bank.model;

import com.bank.constants.AccountType;
import com.bank.util.IDGenerator;

public class Account {
    protected String accountNumber;
    protected User user;
    protected double balance;
    protected AccountType accountType;

    IDGenerator idGen = new IDGenerator();

    public Account(User user, double balance, AccountType accountType) {
        this.user = user;
        this.balance = balance;
        this.accountType = accountType;
        this.accountNumber = idGen.generateAccountNum(accountType);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

//    public void setAccountNumber(String accountNumber) {
//        this.accountNumber = accountNumber;
//    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public void deposit(double val){
        this.balance += val;
    }

//    public String withdraw(double val){
//        if(balance < val){
////            System.out.println("Balance is low");
//            return "Balance is low";
//        }else{
//            this.balance -= val;
//            return  "Successfully Withdrawn";
//        }
//    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", user=" + user +
                ", balance=" + balance +
                ", accountType=" + accountType +
                ", idGen=" + idGen +
                '}';
    }
}
