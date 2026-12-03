package com.microservices;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Account account= new Account(101,"vinamr",500);


        System.out.println("AccountHolder:"+account.getAccountHolderName());
        System.out.println("balance:"+account.getBalance());

        account.deposite(2000);
        account.withdraw(10000);


    }
}