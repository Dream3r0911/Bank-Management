package com.bank.app;

import com.bank.constants.AccountType;
import com.bank.exception.InvalidInput;
import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.User;
import com.bank.service.BankService;
import com.bank.service.BankServiceImpl;
import com.sun.source.tree.TryTree;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bs = new BankServiceImpl();
//        BankService bk = new BankServiceImpl();
//        bk.createAccount();
        boolean run = true;

        while(run){
            try{
                System.out.println();
                System.out.println("Choose Action: ");
                System.out.println("1. Create Account");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Show Account Details");
                System.out.println("5. Show All Accounts");
                System.out.println("6. Show Transactions");
                System.out.println("0. Exit");
                System.out.println();
                int choice = 0;
                System.out.print("Choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice){
                    case 1:
                        bs.createAccount();
                        break;
                    case 2:
                        bs.depositMoney();
                        break;
                    case 3:
                        bs.withdrawMoney();
                        break;
                    case 4:
                        bs.showAccountDetails();
                        break;
                    case 5:
                        bs.showAllAccounts();
                        break;
                    case 6:
                        bs.showTransactions();
                        break;
                    case 0:
                        run = false;
                        break;
                    default:
                        throw new InvalidInput("Invalid input");
                }
            }catch (InvalidInput e){
                System.out.println();
                System.out.println(e);
                System.out.println();
            }catch (InputMismatchException e){
                System.out.println(e + " : Invalid Input");
            }catch (Exception e){
                System.out.println(e);
            }


        }



//        boolean run = true;
//        while(run){
//            try{
//                bs.createAccount();
//
//                bs.showAccountDetails();
//
//                bs.depositMoney();
//
//                bs.showAccountDetails();
//
//                bs.withdrawMoney();
//
//                bs.showAccountDetails();
//
//                bs.showAllAccounts();
//
//                run = false;
//
//            }catch (Exception e){
//                System.out.println(e);
//                run = true;
//            }
//        }


    }
}
