package com.bank.app;

import com.bank.constants.AccountType;
import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.User;
import com.bank.service.BankService;
import com.bank.service.BankServiceImpl;

import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {

        BankService bs = new BankServiceImpl();
        BankService bk = new BankServiceImpl();
        bk.createAccount();
        bs.createAccount();

    }
}
