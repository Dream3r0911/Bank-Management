package com.bank.repository;

import com.bank.model.Account;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class BankRepository {

    public static HashMap<String, Account> accounts = new HashMap<>();

//    public ArrayList<String> transactions = new ArrayList<>();

    public static HashMap<String, ArrayList<String>> transactions = new HashMap<>();


//    public ArrayList<ArrayList<Integer>> temp = new ArrayList<>();
//
//    public void tempMethod(){
////        temp.add(l1);
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter num of arrays: ");
//        int arr = sc.nextInt();
//        System.out.println("Enter num of elements in arrays: ");
//        int arrSize = sc.nextInt();
//        int ele;
//        ArrayList<Integer> l1;
//
//        for(int i = 0; i < arr; i++){
//            l1 = new ArrayList<>();
//            System.out.println("Enter elements of arr " + i + ":");
//            for(int j = 0; j < arrSize; j++){
//                ele = sc.nextInt();
//                l1.add(ele);
//            }
//            temp.add(l1);
//        }
//
//        System.out.println("The 2D array elements are: ");
//
//        for(ArrayList<Integer> a : temp){
//            for(Integer e : a){
//                System.out.print(e + " ");
//            }
//            System.out.println();
//        }
//    }
//
//    public static void main(String[] args) {
//        BankRepository br = new BankRepository();
//        br.tempMethod();
//    }

}
