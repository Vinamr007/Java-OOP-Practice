package com.microservices;


public class Main {
    public static void main(String[] args) {

        Account account = new SavingAccount(
                101, "Vinamr", 10000, 2000
        );

        System.out.println("===== BANK MANAGEMENT SYSTEM =====");

        System.out.println("Account Holder: " +
                account.getAccountHolderName());

        System.out.println("Initial Balance: " +
                account.getBalance());


        try {
            account.withdraw(3000);
        }catch(InsufficentBalanceException e){
            System.out.println("Transaction Failed"+e.getMessage());
        }


        account.displayAccountType();

        Intrest intrestAccount=(Intrest)account;
        intrestAccount.calculateIntrest();


        System.out.println("Final Balance: " +
                account.getBalance());

        System.out.println("Program continues successfully!");

    }
}