package com.bank.service;

import com.bank.constants.AccountType;
import com.bank.exception.AccountNotFound;
import com.bank.exception.InsufficientBalance;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.repository.BankRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class BankServiceImpl implements BankService{
    Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.println("Creating User");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Phone number: ");
        String phoneNum = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();

        User u1 = new User(name, phoneNum, email, address);

        System.out.println("Choose account type: ");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        AccountType at;
        Account ac1 = new Account(u1, 0,  AccountType.NULL);

        int choice = sc.nextInt();
//        sc.nextLine();

        boolean run = true;

        double balance = 0;

        while(run){
            switch (choice){
                case 1:
                    at = AccountType.SAVING;
                    run = false;
                    sc.nextLine();
                    System.out.println("Enter Balance: ");

                    balance = sc.nextInt();

                    while(balance <= 10000){
                        System.out.println("Balance less than 10000 not allowed.");
                        System.out.println("Enter Balance: ");
                        balance = sc.nextInt();
                    }
                    sc.nextLine();
                    ac1 = new Account(u1, balance, at);
                    break;

                case 2:
                    at = AccountType.CURRENT;
                    run = false;
                    System.out.println("Enter Balance: ");
                    balance = sc.nextInt();
                    sc.nextLine();
                    ac1 = new Account(u1, balance, at);
                    break;

                default:
                    System.out.println("Wrong input. Enter again: ");
                    System.out.println("1. Savings");
                    System.out.println("2. Current");
                    choice = sc.nextInt();
                    sc.nextLine();
            }
        }

//        System.out.println(u1);
        System.out.println(ac1);

        BankRepository.accounts.put(ac1.getAccountNumber(), ac1);
        String record = LocalDateTime.now() + " | " + " credit " + " | " + balance;
//        BankRepository.transactions.add(record);

        System.out.println("Account Created Successfully");

        ArrayList<String> temp = new ArrayList<>();
        temp.add(record);
        BankRepository.transactions.put(ac1.getAccountNumber(), temp);
//        BankRepository.transactions.get(ac1.getAccountNumber()).add(record);

//        System.out.println(BankRepository.transactions.get(ac1.getAccountNumber()));
    }

    @Override
    public void depositMoney() {
//        boolean run = true;
        Account acc;
        sc.nextLine();
        System.out.print("Enter account number to deposit: ");
        String accn = sc.nextLine();
        if(BankRepository.accounts.containsKey(accn)){
            acc = BankRepository.accounts.get(accn);
//            run = false;
            System.out.print("Enter amount to deposit: ");
            double val = sc.nextDouble();
            acc.setBalance(acc.getBalance() + val);
            String record = LocalDateTime.now() + " | " + " credit " + " | " + acc.getBalance();
//            BankRepository.transactions.add(record);
            BankRepository.transactions.get(accn).add(record);
        }else{
//            System.out.println("Account not exist. Try Again");
            throw new AccountNotFound("Account not Found");
        }
    }

    @Override
    public void withdrawMoney() {
        Account acc;
        sc.nextLine();
        System.out.print("Enter account number to withdraw: ");
        String accn = sc.nextLine();
        if(BankRepository.accounts.containsKey(accn)){
            acc = BankRepository.accounts.get(accn);
//            run = false;
            System.out.print("Enter amount to withdraw: ");
            double val = sc.nextDouble();
//            acc.setBalance(acc.getBalance() + val);
            if(acc.getBalance() < val){
                throw new InsufficientBalance("Insufficient Balance");
            }else{
                acc.setBalance(acc.getBalance() - val);
                String record = LocalDateTime.now() + " | " + " debit " + " | " + acc.getBalance();
//                BankRepository.transactions.add(record);
//                BankRepository.transactions.put
                BankRepository.transactions.get(accn).add(record);
            }
        }else{
            throw new AccountNotFound("Account not Found");
        }
    }

    @Override
    public void showAccountDetails() {
        sc.nextLine();
        System.out.println("Enter account number to check details: ");
        String accn = sc.nextLine();

        if(BankRepository.accounts.containsKey(accn)){
            Account acc = BankRepository.accounts.get(accn);
            System.out.println(acc);
        }else{
            throw new AccountNotFound("Account not Found");
        }

    }

    @Override
    public void showAllAccounts() {
        System.out.println("All Accounts: ");
        System.out.println(BankRepository.accounts.values());
    }

    @Override
    public void showTransactions(){
        sc.nextLine();
        System.out.print("Enter account number to check details: ");
        String accn = sc.nextLine();

        System.out.print("Enter Page number to view from: ");
        int pagen = sc.nextInt();

        int recPerPage = 2;

        if(BankRepository.accounts.containsKey(accn)){
//            Account acc = BankRepository.accounts.get(accn);
//            System.out.println(acc);
            System.out.println("Transaction records: ");
//            System.out.println(BankRepository.transactions);

//            for(int i = 0; i < BankRepository.transactions.size(); i++){
//                System.out.println(BankRepository.transactions.get(i));
//            }

            for(int i = recPerPage * (pagen - 1); i < Math.min(recPerPage * (pagen - 1) + recPerPage, BankRepository.transactions.get(accn).size()) ; i++){
                System.out.println(BankRepository.transactions.get(accn).get(i));
            }


        }else{
            throw new AccountNotFound("Account not Found");
        }
    }

}
