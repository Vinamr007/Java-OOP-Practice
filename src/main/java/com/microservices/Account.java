package com.microservices;

import java.util.Scanner;

public abstract class Account implements Transaction {
private int accountNumber;
private String accountHolderName;
private double balance;


public abstract void displayAccountType();

// constructor
     public Account(int accountNumber, String accountHolderName, double balance) {
         this.accountNumber = accountNumber;
         this.accountHolderName=accountHolderName;
         this.balance=balance;
     }

     //  getter & setter
    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }



    // method

    public void deposite(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("deposite Successful !");
            System.out.println("updatedBalance"+balance);

        }else{
            System.out.println("invalid deposite amount");
        }

    }


    public void withdraw(double amount){
         if(amount<=0){
        throw new InsufficentBalanceException(" withdrawal amount must be grater then zero");
         }
         else if(amount>balance){
            throw new InsufficentBalanceException("insufficent Balance ! Available Balance :"+balance)      ;
         }else{
             balance-=amount;
             System.out.println("withdraw Successful !");
             System.out.println("updatedBalance"+balance);
         }
    }

}
