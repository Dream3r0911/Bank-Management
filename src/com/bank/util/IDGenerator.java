package com.bank.util;

import com.bank.constants.AccountType;
import com.bank.model.Account;

import java.util.UUID;

public class IDGenerator {
//    static int currentUserID = 0;
    static int currentAccountNum = 0;
    static int savingsAccountNum = 0;

    public String generateAccountNum(AccountType accountType){
        if(accountType == AccountType.CURRENT){
            currentAccountNum++;
            return currentAccountNum + "_CUR";
        }else if(accountType == AccountType.SAVING){
            savingsAccountNum++;
            return savingsAccountNum + "_SAV";
        }
        else{
            return "";
        }
    }

    public String generateUserID(){
//        currentUserID++;
//        return currentUserID + "";
        return UUID.randomUUID().toString();
    }


}
