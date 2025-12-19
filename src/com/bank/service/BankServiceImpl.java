package com.bank.service;

import com.bank.constants.AccountType;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.repository.BankRepository;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;

public class BankServiceImpl implements BankService{
    public void createAccount() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Creating User");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("\nPhone number: ");
        String phoneNum = sc.nextLine();
        System.out.print("\nEmail: ");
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
                    ac1 = new Account(u1, balance, at);
                    break;

                case 2:
                    at = AccountType.CURRENT;
                    run = false;
                    System.out.println("Enter Balance: ");
                    balance = sc.nextInt();
                    ac1 = new Account(u1, balance, at);
                    break;

                default:
                    System.out.println("Wrong input. Enter again: ");
                    System.out.println("1. Savings");
                    System.out.println("2. Current");
                    choice = sc.nextInt();
            }
        }

//        System.out.println(u1);
        System.out.println(ac1);

        BankRepository.accounts.put(ac1.getAccountNumber(), ac1);
        String record = LocalDateTime.now() + " | " + " credit " + " | " + balance;
        BankRepository.transactions.add(record);
    }
}
