package com.bank.model;

import com.bank.util.IDGenerator;

public class User {
    private String name;
    private String userID;
    private String mobileNum;
    private String emailID;
    private String address;

    IDGenerator idGen = new IDGenerator();

    public User(String name, String mobileNum, String emailID, String address) {
        this.name = name;
        this.mobileNum = mobileNum;
        this.emailID = emailID;
        this.address = address;
        this.userID = idGen.generateUserID();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNum() {
        return mobileNum;
    }

    public void setMobileNum(String mobileNum) {
        this.mobileNum = mobileNum;
    }

    public String getUserID() {
        return userID;
    }

//    public void setUserID(String userID) {
//        this.userID = userID;
//    }

    public String getEmailID() {
        return emailID;
    }

    public void setEmailID(String emailID) {
        this.emailID = emailID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", userID='" + userID + '\'' +
                ", mobileNum='" + mobileNum + '\'' +
                ", emailID='" + emailID + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
