package com.microservices;


public class Main {
    public static void main(String[] args) {

        Account account = new SavingAccount(
                101, "Vinamr", 10000, 2000
        );

        System.out.println("Account Holder: " +
                account.getAccountHolderName());

        System.out.println("Balance: " +
                account.getBalance());

        account.deposite(2000);
        account.withdraw(3000);

        account.displayAccountType();

        // Interface implementation
        SavingAccount saving = (SavingAccount) account;
        saving.calculateIntrest();
    }
}